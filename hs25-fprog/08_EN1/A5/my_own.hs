removeZeros :: [Int] -> [Int]
removeZeros list = filter (\x -> x /= 0) list

toPositive :: [Int] -> [Int]
toPositive list = map (\x -> abs x) list

cleanup :: [[Int]] -> [[Int]]
cleanup list = map toPositive (map removeZeros list)
