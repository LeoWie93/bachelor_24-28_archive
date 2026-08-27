main :: IO ()
main = do
  putStrLn "Welcome to mini calc.\n"
  forever loop

forever :: IO () -> IO ()
forever a = do
  a
  forever a

loop = do
  putStrLn "Operation (/|*|+|-)"
  operation <- getLine

  putStrLn "Please enter your first number:"
  firstInput <- getLine
  let first = read firstInput :: Int

  putStrLn "Please enter second number:"
  secondInput <- getLine
  let second = read secondInput

  let res = getOperator operation (realToFrac first) (realToFrac second)
  putStrLn ("Your result: " ++ firstInput ++ " + " ++ secondInput ++ " : " ++ show res ++ "\n\n")

arithemticCall :: (Fractional a) => String -> a -> a -> a
arithemticCall "/" a b = a / b
arithemticCall "*" a b = a * b
arithemticCall "+" a b = a + b
arithemticCall "-" a b = a - b
arithemticCall _ a b = error "not supported operator"
