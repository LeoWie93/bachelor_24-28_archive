module He.Html where

import Data.List (intersperse)

{-# ANN module "HLint: ignore Eta reduce" #-}

type Html = String

nbsp :: Html
nbsp = "&nbsp;"

e :: String -> Html -> Html
e tagName innerHTML = ea tagName [] innerHTML

ea :: String -> [(String, String)] -> Html -> Html
ea tagName attrs innerHTML = concat [ea_ tagName attrs, innerHTML, "</" ++ tagName ++ ">"]

-- Use this function for self-closing tags like <img> or <br>
ea_ :: String -> [(String, String)] -> Html
ea_ tagName attrs = "<" ++ tagName ++ attrsHtml attrs ++ ">"

attrsHtml :: [(String, String)] -> String
attrsHtml [] = []
attrsHtml as = concat $ " " : intersperse " " (map attrHtml as)
  where
    attrHtml (key, value) = key ++ "='" ++ value ++ "'"

link :: String -> String -> Html
link text url = ea "a" [("href", url)] text
