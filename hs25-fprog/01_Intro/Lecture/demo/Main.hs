{-# LANGUAGE OverloadedStrings #-}
module Main where

import Web.Scotty

main = scotty 3000 $
    get "/:word" $ do
        word <- pathParam "word"
        html ("<h1>fprog is " <> word <> "!</h1>")

