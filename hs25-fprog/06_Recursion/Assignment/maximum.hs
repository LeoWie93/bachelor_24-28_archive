max' :: (Ord b) => b -> b -> b
max' a b
  | a >= b = a
  | a < b = b

-- max' a b = if a>=b then a else b

maxl :: (Ord a) => [a] -> a
maxl (x : xs) = case xs of
  [] -> x
  _ -> max' x lower
  where
    lower = maxl xs
