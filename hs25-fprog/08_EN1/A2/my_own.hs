data Material = Paper | Electronic deriving (Eq, Show)

data Type = Fiction | Drama | Poetry deriving (Eq, Show)

data Book = MkBook Type Material deriving (Eq, Show)

material :: Book -> Material
material (MkBook _ m) = m

toElectronic :: Book -> Book
toElectronic (MkBook t _) = MkBook t Electronic

toJSON :: Book -> String
toJSON (MkBook t m) = "{ 'type':'" ++ t ++ "', 'material':'" ++ m ++ "' }"
