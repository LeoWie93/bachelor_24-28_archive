{- Arbeitsblatt: Recursion II -}

{-
Gesucht sind jeweils eigene rekursive Definitionen, ohne die Verwendung
von Standardfunktionen.

Falls Sie die Aufgaben einfach finden, implementieren Sie die folgenden
Funktionen komplett, d.h. überprüfen Sie auch die übergebenen Parameter
ob sie überhaupt sinnvoll sind. Sie können mit error „eine Fehlermeldung“
eine Meldung auf der Konsole ausgeben und das Programm abbrechen.
-}

-- Aufgabe 1
-- Implementieren Sie eine Funktion welche die Länge einer Liste bestimmt:

len :: [a] -> Int
len [] = 0
len (_ : xs) = 1 + len xs

len' :: [a] -> Int
len' list = getLen list 0
  where
    getLen :: [a] -> Int -> Int
    getLen [] acc = acc
    getLen (_ : xs) acc = getLen xs (acc + 1)

-- Aufgabe 2
-- Implementieren Sie eine Funktion, welche überprüft ob in einer Liste von
-- Bool alle Werte True sind.
-- Hinweis: allTrue [] soll auf True evaluieren.

allTrue :: [Bool] -> Bool
allTrue [] = True
allTrue (x : xs) = if x then allTrue xs else False

-- Aufgabe 3
-- Implementieren Sie eine Funktion, welche aus einer List eine Teilliste extrahiert,
-- indem dessen Startposition und Länge gegeben ist.

sublist :: Int -> Int -> [a] -> [a]
sublist _ 0 _ = []
sublist _ _ [] = error "can't operate on an empty list"
sublist from to xs = getStart' 0 from to xs
  where
    getStart' index from to (x : xs)
      | index < from = getStart' (index + 1) from to xs
      | index == from = gatherList' index from to (x : xs)
      where
        gatherList' index from to (x : xs)
          | index < to = x : gatherList' (index + 1) from to xs
          | index == to = [x]

-- Beispiel: sublist 3 7 "Hello World" == "lo Worl"

sublist' :: Int -> Int -> [a] -> [a]
sublist' _ 0 _ = []
sublist' _ _ [] = error "can't operate on an empty list"
sublist' 0 l (x : xs) = x : sublist' 0 (l - 1) xs
sublist' s l (_ : xs) = sublist' (s - 1) l xs

-- Aufgabe 4
-- Implementieren Sie eine Funktion, welche eine Liste an eine andere Liste anhängt:

(+++) :: [a] -> [a] -> [a]
(+++) [] bs = bs
(+++) (x : xs) bs = x : xs +++ bs

todo :: a
todo = error "todo"
