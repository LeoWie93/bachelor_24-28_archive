import Data.ByteString (find)

data Customer = MkCustomer {email :: String, nr :: Int} deriving (Eq, Show)

data Order = MkOrder {custnr :: Int, prod :: String, price :: Double} deriving (Eq, Show)

findCustomerId :: [Customer] -> String -> Maybe Int
findCustomerId [] m = Nothing
findCustomerId (MkCustomer email nr : xs) m
  | m == email = Just nr
  | otherwise = findCustomerId xs m

getBill :: [Order] -> Int -> String -> [Double]
getBill [] nr p = []
getBill (MkOrder custnr prod price : xs) nr p
  | p == prod && custnr == nr = price : getBill xs nr p
  | otherwise = getBill xs nr p
