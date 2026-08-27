secret1 :: (a, (c, d, b)) -> ((c, a), d, b)
secret1 (a, (c, d, b)) = ((c, a), d, b)

secret2 :: a -> (b -> a -> c) -> (a -> b) -> c
secret2 x second third = second (third x) x
