type Vector = (Int, Int)

type M22 = (Vector, Vector)

add :: M22 -> M22 -> M22
add m1 m2 = (addVector m11 m21, addVector m12 m22)
  where
    m11 = fst m1
    m12 = snd m1
    m21 = fst m2
    m22 = snd m2

sub :: M22 -> M22 -> M22
sub m1 m2 = (subVector m11 m21, subVector m12 m22)
  where
    m11 = fst m1
    m12 = snd m1
    m21 = fst m2
    m22 = snd m2

mul :: M22 -> M22 -> M22
mul
  ( (a1, c1),
    (b1, d1)
    )
  ( (a2, c2),
    (b2, d2)
    ) =
    ( (a1 * a2 + c1 * b2, a1 * c2 + c1 * d2),
      (b1 * a2 + d1 * b2, b1 * c2 + d1 * d2)
    )

-- mul m1 m2 =
--   ( (mulCellsWithRow (fst m11) (fst m12) m21, mulCellsWithRow (fst m11) (fst m12) m22),
--     (mulCellsWithRow (snd m11) (snd m12) m21, mulCellsWithRow (snd m11) (snd m12) m22)
--   )
--   where
--     m11 = fst m1
--     m12 = snd m1
--     m21 = fst m2
--     m22 = snd m2

mulCellsWithRow :: Int -> Int -> Vector -> Int
mulCellsWithRow a b vector = a * fst vector + b * snd vector

addVector :: Vector -> Vector -> Vector
addVector (a, b) (c, d) = (a + c, b + d)

subVector :: Vector -> Vector -> Vector
subVector (a, b) (c, d) = (a - c, b - d)
