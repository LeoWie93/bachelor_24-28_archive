alternate' :: [a] -> [a] -> [a]
alternate' [] bs = bs
alternate' as [] = as
alternate' (a : as) (b : bs) = [a] ++ [b] ++ alternate' as bs
