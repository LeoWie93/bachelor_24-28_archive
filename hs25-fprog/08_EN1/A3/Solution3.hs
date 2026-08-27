module A3.Solution3 where

import Lib.FprogTest

{- 1.
Implementieren Sie die Funktionen `secret1` und `secret2` mit den gegeben Typen.
Endlosscheifen und error, undefined, etc. sind nicht erlaubt.
Die Typsignaturen dürfen nicht verändert werden.
-}

secret1 :: (a,(c,d,b)) -> ((c,a),d,b)
secret1 (a,(c,d,b)) = ((c,a),d,b)


secret2 :: a -> (b -> a -> c) -> (a -> b) -> c
secret2 a f g = f (g a) a