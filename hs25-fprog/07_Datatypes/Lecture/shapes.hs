{-# OPTIONS_GHC -Wall #-}

-- In diesem Arbeitsblatt implementieren wir eine kleine Bibliothek für den
-- Umgang mit Figuren.

-- a) Definieren Sie den Datentyp Shape.
-- Zwei Formen werden von der Bibliothek unterstützt:
-- - Kreis: Die Grösse wird über den Radius angegeben
-- - Rechteck: Die Grösse wird über die Länge und die Breite angegeben
--
-- Hinweis: Verwenden Sie deriving (Show) damit Ihr Datentyp auf in einen
-- lesbaren String übersetzt werden kann.

data Shape
  = Ellipse {radius :: Float}
  | Rect {widht :: Float, height :: Float}
  deriving (Show)

-- b) Definieren Sie die Funktion circumference, die den Umfang einer Form berechnet:
-- Hinweis: Die Kreiskonstante π ist vordefiniert unter dem Namen pi.

circumference :: Shape -> Float
circumference (Ellipse radius) = 2 * radius * pi
circumference (Rect width height) = 2 * (width + height)

-- c) Gegeben ist der Datentyp Point. Ein Punkt beschreibt mit zwei Float
-- Werten eine X/Y Koordinate in der Ebene.

data Point = MkPoint Float Float deriving (Show)

-- Definieren Sie den Typ Figure. Eine Figure ist ein positioniertes Shape.
-- Verwenden Sie als Komponenten den Typ Point und den Typ Shape.

data Figure = MkFigure Point Shape deriving (Show)

-- d) Definieren Sie die Funktion um eine Figur zu verschieben.
-- Der erste Float ist die Differenz in Richtung x und der zweite Float ist
-- die Differenz in Richtung y.

movePoint :: Point -> Float -> Float -> Point
movePoint (MkPoint x y) dx dy = MkPoint (x + dx) (y + dy)

move :: Figure -> Float -> Float -> Figure
move (MkFigure p s) dx dy = MkFigure (movePoint p dx dy) s

data Validated a = Ok a | Nok String deriving (Show)

validatedEmail :: String -> Validated String
validatedEmail string = Ok string
