safeHead :: [a] -> Maybe a
safeHead [] = Nothing
safeHead (x : _) = Just x

safeTail :: [a] -> Maybe [a]
safeTail [] = Nothing
safeTail (_ : xs) = Just xs

safeMax :: (Ord a) => [a] -> Maybe a
safeMax [] = Nothing
safeMax [a] = Just a
safeMax (x : y : xs) = if x >= y then safeMax (x : xs) else safeMax (y : xs)

-- FileSystem example

data FS = Folder String [FS] | File String deriving (Show)

fileSystem = Folder "home" [File "bashrc", Folder "config" [File ".nvim", File "thunar"]]

allFiles :: FS -> [FS]
allFiles (File f) = [File f]
allFiles (Folder _ fs) = concat (map allFiles fs)

--- Natural numbers as a recursive data type
data Nat = Z | S Nat deriving (Show)

one = S Z

two = S (S Z)

three = S (S (S Z))

add :: Nat -> Nat -> Nat
add Z n = n
add (S m) n = S (add m n)
