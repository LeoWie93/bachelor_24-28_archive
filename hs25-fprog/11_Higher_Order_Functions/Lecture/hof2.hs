keep :: (a -> Bool) -> [a] -> [a]
keep f [] = []
keep f (x : xs)
  | f x = x : keep f xs
  | otherwise = keep f xs

evens = keep (\a -> even a)

evenInts = evens [1, 2, 3, 4, 5]

data Student = MKStudent {email :: String, grade :: Float} deriving (Show)

goodS = keep (\s -> grade s > 5)

goodStudents = goodS [(MKStudent "bad" 4), (MKStudent "good" 5.1)]
