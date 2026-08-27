data FS = File String | Folder String [FS] deriving (Eq, Show)

countFilesByName :: String -> FS -> Int
countFilesByName q (File name) = if name == q then 1 else 0
countFilesByName q (Folder name xs) = sum (map (\x -> countFilesByName q x) xs)

-- get frequence of chars in String
type CharFreq = [(Char, Int)]

getCharFreq :: String -> CharFreq
getCharFreq [] = []
getCharFreq (x : xs) = update x (getCharFreq xs)

update :: String -> CharFreq -> CharFreq
