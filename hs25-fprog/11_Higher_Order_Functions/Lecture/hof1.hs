transform :: (a -> b) -> [a] -> [b]
transform f [] = []
transform f (x : xs) = f x : transform f xs

squares = transform (\a -> a * a)

data Student = MKStudent {email :: String, grade :: Float} deriving (Show)

emails = transform (\s -> (email s))

mails = emails [(MKStudent "mail" 12), (MKStudent "another@mail" 2)]
