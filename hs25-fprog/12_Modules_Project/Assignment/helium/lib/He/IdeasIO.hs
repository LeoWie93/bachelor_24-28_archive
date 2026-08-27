module He.IdeasIO where

import Data.List (isInfixOf)
import System.Directory (listDirectory)

type FileName = String

type FileContent = String

type FileWithContent = (FileName, FileContent)

getIdeasDirContent :: IO [String]
getIdeasDirContent = listDirectory "ideas/"

processFileName :: FileName -> IO FileWithContent
processFileName s = do
  content <- readFile $ "ideas/" ++ s
  return (s, content)

getFileAssociations :: [FileWithContent] -> [(FileName, [FileName])]
getFileAssociations xs = foldl step [] xs
  where
    step acc fwc = (fst fwc, map fst $ filterForOccurrence (fst fwc) xs) : acc
    filterForOccurrence ideaName others = filter (\a -> isInfixOf ideaName (snd a)) others

-- getFileAssociations xs = map (\x -> (fst x, map fst $ filterForOccurrence (fst x) xs)) xs
--   where
--     filterForOccurrence name xs = filter (\x -> isInfixOf name (snd x)) xs
