incAll :: [Int] -> [Int]
incAll xs = map (\x -> x + 1) xs

addToAll :: Int -> [Int] -> [Int]
addToAll c xs = map (\a -> a + c) xs

keepOld :: [Int] -> [Int]
keepOld xs = filter (\a -> a > 90) xs

dropShort :: [String] -> [String]
dropShort xs = filter (\x -> length x > 1) xs
