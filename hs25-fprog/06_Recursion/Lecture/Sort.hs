isort :: [Int] -> [Int]
isort [] = []
isort (i : is) = insert i (isort is)

insert :: (Ord a) => a -> [a] -> [a]
insert a [] = [a]
insert a (b : bs)
  | a < b = a : b : bs
  | otherwise = b : insert a bs
