module A5.Solution5 where

import Lib.FprogTest
import Data.Char (toLower)



{- 1.
Implementieren Sie die Funktion removeZeros, die eine Liste von Int's nimmt
und alle 0 Werte entfernt.
-}
removeZeros :: [Int] -> [Int]
removeZeros = filter (/=0)


{- 2.
Implementieren Sie die Funktion toPositive, die eine Liste von Int's nimmt und alle
Werte positiv macht. Verwenden Sie dazu die Funktion `abs`.
-}
toPositive :: [Int] -> [Int]
toPositive = map abs


{- 3. 
Implementieren Sie die Funktion cleanup, die eine Liste von Listen von Int's nimmt,
bei jeder inneren Liste die 0 Werte entfernt, danach die leeren Listen entfernt
und die Ints der verbleibenen Listen auf positive Ints normalisiert.
Verwenden Sie dazu auch die Funktionen aus 1. und 2.
-}
cleanup :: [[Int]] -> [[Int]]
cleanup = map toPositive . filter (not . null) . map removeZeros
