data CharTree = L Char | B CharTree Char CharTree

inorder :: CharTree -> String
inorder (L c) = [c]
inorder (B l m r) = inorder l ++ [m] ++ inorder r
