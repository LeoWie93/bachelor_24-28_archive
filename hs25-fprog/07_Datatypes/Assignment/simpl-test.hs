data Expr
  = Const Int
  | Add Expr Expr
  | Mul Expr Expr
  deriving (Show, Eq)

simpl :: Expr -> Expr
simpl exp = simplD exp
  where
    simplD (Add l r) = simplU (Add (simplD l) (simplD r))
    simplD (Mul l r) = simplU (Mul (simplD l) (simplD r))
    simplD e = e
    simplU (Add (Const 0) r) = r
    simplU (Add l (Const 0)) = l
    simplU (Mul (Const 0) r) = Const 0
    simplU (Mul l (Const 0)) = Const 0
    simplU (Mul (Const 1) r) = r
    simplU (Mul l (Const 1)) = l
    simplU e = e
