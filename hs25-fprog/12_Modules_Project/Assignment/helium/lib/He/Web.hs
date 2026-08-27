{-# LANGUAGE OverloadedStrings #-}

module He.Web where

import qualified Data.Text.Lazy as LT
import He.IdeasIO (getFileAssociations, getIdeasDirContent, processFileName)
import He.Template
import Network.Wai.Middleware.RequestLogger (logStdoutDev)
import Network.Wai.Middleware.Static
import System.Directory
import Web.Scotty

htmlString :: String -> ActionM ()
htmlString h = html $ LT.pack h

run :: Int -> IO ()
run port = scotty port $ do
  middleware logStdoutDev
  middleware $ staticPolicy (noDots >-> addBase "static")

  get "/" homeAction

  get "/he/:idea" $ do
    idea <- captureParam "idea"
    exists <- liftIO (doesFileExist ("ideas/" ++ idea))
    if exists
      then do
        content <- liftIO (readFile ("ideas/" ++ idea))
        fileNames <- liftIO getIdeasDirContent
        filesWithContent <- liftIO $ mapM processFileName fileNames
        let filesWithAssosications = getFileAssociations filesWithContent
        htmlString $
          template $
            unlines
              [ htmlForm idea content,
                ideaCollection fileNames,
                mermaidHtml filesWithAssosications
              ]
      else
        htmlString $ template "Note does not exist"

  post "/he/save" $ do
    -- Validate required params on the server side
    idea <- formParam "idea"
    content <- formParam "content"
    _ <- liftIO $ writeFile ("ideas/" ++ idea) content
    redirect "/"

  post "/he/:idea/delete" $ do
    idea <- captureParam "idea"
    exists <- liftIO (doesFileExist ("ideas/" ++ idea))
    if exists
      then do
        _ <- liftIO $ removeFile ("ideas/" ++ idea)
        redirect "/"
      else
        redirect "/"

homeAction :: ActionM ()
homeAction = do
  fileNames <- liftIO getIdeasDirContent
  filesWithContent <- liftIO $ mapM processFileName fileNames
  let filesWithAssosications = getFileAssociations filesWithContent
  htmlString $
    template $
      unlines
        [ htmlForm "" "",
          ideaCollection fileNames,
          mermaidHtml filesWithAssosications
        ]
