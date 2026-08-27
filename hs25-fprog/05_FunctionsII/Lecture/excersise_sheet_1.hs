old :: Int -> Bool
old age = age > 90

drop3 = drop 3 [11, 1, 1, 1, 1, 1, 1, 2]

-- map :: (a,b) -> [a] -> [b]
-- snd :: (x,y) -> y
-- [(a,b)] -> [b]
handleSecond = map snd

-- [Int] -> [Int]
over90 = filter old

-- [[b]] -> [b]
mapHead = map head

wrap :: String -> String -> String -> String
wrap pre post text = pre ++ text ++ post

-- [a] -> [b]
mapWrap = map (wrap "/*" "*/")
