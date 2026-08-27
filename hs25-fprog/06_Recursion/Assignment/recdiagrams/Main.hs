{- # LANGUAGE NoMonomorphismRestriction, FlexibleContexts # -}
import System.Environment (withArgs)
import Diagrams.Prelude
import Diagrams.Backend.SVG.CmdLine

-- Don't forget to add a type signature (:: Diagram B) to your creation
main = withArgs (words "-o diagram.svg -w 400") (defaultMain diag)
  where diag = diag2 10 :: Diagram B

atopExample, besideExample, aboveExample :: Diagram B
atopExample   = fc black (square 1) `atop` circle 1
besideExample = fc black (square 1) ||| circle 1
aboveExample  = fc black (square 1) === circle 1

diag1, diag2 :: Double -> Diagram B
diag1 0 = mempty
diag1 n = eqTriangle n `atop` diag1 (n-1)

diag2 n = cir n True
          where cir :: Double -> Bool -> Diagram B
                cir 0 _ = mempty
                cir n c
                  | c = fc black (circle n) `atop` cir (n-1) (not c)
                  | otherwise = fc white (circle n) `atop` cir (n-1) (not c)
