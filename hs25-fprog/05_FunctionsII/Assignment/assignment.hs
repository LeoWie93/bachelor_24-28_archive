-- exercise 1
add' :: (Int, Int) -> Int
add' (a, b) = a + b

-- we wrap the function call with our desired one
-- only after all needed arguments arge given => we call the inital function as she expects it (the initial function does not know what is happening, stays the same)
curry' :: ((a, b) -> c) -> (a -> b -> c)
curry' f = \x -> \y -> f (x, y)

uncurry' :: (a -> b -> c) -> (a, b) -> c
uncurry' f = \(x, y) -> f x y

add :: Int -> Int -> Int
-- add x y = x + y
add = \x y -> x + y

-- exercise 2
flip' :: (a -> b -> c) -> (b -> a -> c)
-- parameter syntax
-- flip' f x y = f y x
-- lambda syntax
flip' f = \x y -> f y x

-- the new type is Int -> [String]
flippedReplicate = flip' replicate "hatschi"

-- just flipped the params
flippedAdd = flip' add
