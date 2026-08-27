module Main where

import qualified Data.ByteString.Lazy.Char8 as L8
import Network.HTTP.Client
import Network.HTTP.Client.TLS
import System.Environment

-- cabal repl
-- :main Arg1
-- :set args Arg1
-- cabal run webclient Arg1
main :: IO ()
main = do
  putStrLn "Load the current weather from https://wttr.in"
  args <- getArgs
  let firstArg = if length args > 0 then head args else error "no arg"
  putStrLn ("Searching for: " ++ firstArg)
  let url = "https://wttr.in/" ++ firstArg ++ "?format=3"
  manager <- newManager tlsManagerSettings
  putStrLn "build manager"
  request <- parseRequest url
  putStrLn "build request"
  body <- httpLbs request manager
  putStrLn "build body"
  let response = responseBody body
  putStrLn "got body"
  L8.putStrLn response
