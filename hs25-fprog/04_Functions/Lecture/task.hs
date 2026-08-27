{-# OPTIONS_GHC -Wall #-}

-- implement a function that switches the first two elements of a list
switchFirstTwo :: [a] -> [a]
switchFirstTwo [] = []
switchFirstTwo (a : []) = [a]
switchFirstTwo (a : b : []) = [b, a]
switchFirstTwo (a : b : cs) = [b] ++ [a] ++ cs

-- vector examples
type Vec = (Int, Int)

addVec :: Vec -> Vec -> Vec
addVec (ax, ay) (bx, by) = (ax + bx, ay + by)

addVecOpt :: Vec -> Vec -> Vec
addVecOpt (ax, ay) (bx, by) = (addOpt ax bx, addOpt ay by)

addOpt :: Int -> Int -> Int
addOpt 0 b = b
addOpt a 0 = a
addOpt a b = a + b

-- conditional tasks
-- implement max

max' :: Int -> Int -> Int
-- using guards
-- max' a b
--   | a > b = a
--   | a < b = b
--   | otherwise = a

--  using if else
-- max' a b = if a > b then a else if a < b then b else a

-- using case expression
max' a b = case a > b of
  True -> a
  False -> b

-- binding tasks
-- implement a cuboid function
cuboid :: Float -> Float -> Float -> Float
-- using where
cuboid l w h = baseArea + sideArea + frontArea
  where
    baseArea = 2 * (l * w)
    sideArea = 2 * (w * h)
    frontArea = 2 * (l * h)

-- using let
cuboid l w h =
  let baseArea = 2 * (l * w)
      sideArea = 2 * (w * h)
      frontArea = 2 * (l * h)
   in baseArea + sideArea + frontArea
