countDown :: Int -> [Int]
countDown 0 = [0]
countDown n = n : countDown (n - 1)

countUp :: Int -> [Int]
countUp 0 = [0]
countUp n = countUp (n - 1) ++ [n]

countDownUp :: Int -> [Int]
countDownUp n = countDown n ++ countUp n
