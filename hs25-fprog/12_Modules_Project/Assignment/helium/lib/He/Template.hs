module He.Template where

import He.Html

-- Die folgenden Definitionen zur Erzeugung des Htmls dürfen gerne in ein anderes Modul verschoben werden.
template :: Html -> Html
template htmlBody =
  unlines
    [ "<!DOCTYPE html>",
      ea "html" [("lang", "en")] $
        unlines
          [ htmlHeader,
            link (e "h1" "💡 Helium") "/",
            e "body" htmlBody
          ]
    ]

htmlHeader :: Html
htmlHeader =
  e "head" $
    unlines
      [ ea_ "link" [("rel", "stylesheet"), ("href", "/styles.css")],
        ea_ "meta" [("charset", "utf-8")],
        ea_ "meta" [("name", "viewport"), ("content", "width=device-width, initial-scale=1")],
        e "title" "💡 Helium",
        ea "script" [("type", "module")] mermaidScript
      ]

htmlForm :: String -> String -> Html
htmlForm idea content =
  ea "form" [("id", "createform"), ("method", "post"), ("action", "/he/save")] $
    unlines
      [ ea "div" [] $
          ea "input" [("type", "text"), ("name", "idea"), ("required", "true"), ("value", idea), ("placeholder", "Your Idea")] "",
        ea "div" [] $
          ea "textarea" [("name", "content"), ("required", "true"), ("rows", "12"), ("placeholder", "describe it here")] content,
        ea "div" [] $
          ea "button" [("type", "submit"), ("name", "save")] "Save"
      ]

ideaCollection :: [String] -> Html
ideaCollection fileNames = do
  let h2 = ea "h2" [] "Collection"
  if not $ null fileNames
    then
      unlines
        [ h2,
          ea "table" [] $
            unlines
              [ ea "tr" [] $
                  unlines [ea "th" [] "Idea", ea "th" [] "Actions"],
                unlines (map (\x -> ea "tr" [] (printTableElement x)) fileNames)
              ]
        ]
    else
      unlines
        [ h2,
          ea "p" [] "No entries found"
        ]
  where
    printTableElement x =
      unlines
        [ ea "td" [] $ link x ("/he/" ++ x),
          ea "td" [] $
            ea
              "form"
              [("method", "post"), ("action", "/he/" ++ x ++ "/delete")]
              (ea "button" [("type", "submit")] "Delete")
        ]

mermaidHtml :: [(String, [String])] -> Html
mermaidHtml xs =
  unlines
    [ ea "h2" [] "Graph",
      ea "div" [("class", "mermaid")] $
        unlines
          [ "graph TD",
            getNodes xs,
            getArrows xs,
            getLinks xs
          ]
    ]
  where
    getNodes ns = unlines $ map (\n -> fst n ++ "\n") ns
    getArrows as = unlines $ map (\a -> unlines $ map (\y -> y ++ " --> " ++ fst a) (snd a)) as
    getLinks ls = unlines $ map (\l -> "click " ++ fst l ++ " \"/he/" ++ fst l ++ "\" \"Go to " ++ fst l ++ "\" _blank") ls

mermaidScript :: String
mermaidScript =
  "import mermaid from 'https://cdn.jsdelivr.net/npm/mermaid@10/dist/mermaid.esm.min.mjs';\n\
  \mermaid.initialize({startOnLoad:true});"
