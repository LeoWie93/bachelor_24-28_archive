== Übung 11: Folds ==

In dieser Übung dreht sich alles um folds. Folds implementieren mächtige
Rekursionsmuster mit deren Hilfe Sie einige bekannte andere HOFs
implementieren können:

Aufgabe 1: Filter
Implementieren Sie die Funktion filter' mittels foldr:

> filterR :: (a -> Bool) -> [a] -> [a]
> filterR op xs = foldr step [] xs
>               where step x acc | op x = x : acc
>                                | otherwise = acc
> filterL :: (a -> Bool) -> [a] -> [a]
> filterL op xs = foldl step [] xs
>               where step acc x | op x = acc ++ [x]
>                                | otherwise = acc

Aufgabe 2: Map
a) Implementieren Sie die Funktion mapr mittels foldr.
Sie dürfen nur Lambda Ausdrücke, (:) und foldr verwenden:

> mapr :: (a -> b) -> [a] -> [b]
> mapr op xs = foldr (\a acc -> (op a) : acc) [] xs

b) Implementieren Sie die Funktion mapl mittels foldl.
Sie dürfen nur Lambda Ausdrücke, (++) und foldl verwenden:

> mapl :: (a -> b) -> [a] -> [b]
> mapl op xs = foldl (\acc a -> acc ++ [op a]) [] xs

Aufgabe 3: Length
Implementieren Sie die Funktion lenght' mittels foldr:

> length' :: [a] -> Int
> length' xs = foldr (\x acc -> acc+1) 0 xs


Aufgabe 4: Concat
Implementieren Sie die Funktion concat' mittels foldr:

> concat' :: [[a]] -> [a]
> concat' xss = foldr (\x acc -> x ++ acc) [] xss


