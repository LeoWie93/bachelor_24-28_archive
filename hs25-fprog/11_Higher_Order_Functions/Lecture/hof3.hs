-- sum [] = 0
-- sum (x : xs) = X + sum xs
--
-- product [] = 1
-- product (x : xs) = x * product xs
--
-- or [] = False
-- or (x : xs) = x || or xs
--
-- and [] = True
-- and (x : xs) = x && and xs

aggregate :: (a -> a -> a) -> a -> [a] -> a
aggregate _ a [] = a
aggregate op a (x : xs) = op x (aggregate op a xs)

product' = aggregate (*) 1

productRes = product' [1, 2, 3]

or' = aggregate (||) False

orRes = or' [False, False, False, True] -- True
-- orRes = or' [False, False, False, False] -- evaluates to False

and' = aggregate (&&) True

andRes = and' [True, True, False]
