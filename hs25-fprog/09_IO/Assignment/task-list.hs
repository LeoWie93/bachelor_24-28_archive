import System.Directory (doesFileExist)

type Task = (Bool, String)

type TaskList = [Task]

readTasks :: IO TaskList
readTasks = do
  exists <- doesFileExist "./tasks.txt"
  if not exists
    then return []
    else do
      content <- readFile "./tasks.txt"
      let tasks = if null content then [] else (read content)
      return $! tasks

writeTasks :: String -> TaskList -> IO ()
writeTasks path tasks = writeFile path (show tasks)

addTask :: String -> TaskList -> TaskList
addTask taskName list = list ++ [(False, taskName)]

numberTasks :: TaskList -> [(Int, Task)]
numberTasks tasks = zip [0 ..] tasks

nats :: [Int]
nats = iterate (\x -> x + 1) 0

-- getTaskListFromString :: String -> TaskList
-- getTaskListFromString [] = []
-- getTaskListFromString xs = case xs of
--   [] -> []
--   _ -> getTaskFromRow (getRow xs) : getTaskListFromString (getStringBehindRow xs)
--
-- getRow :: String -> String
-- getRow (',' : xs) = ""
-- getRow (x : xs) = x : getRow xs
--
-- getTaskFromRow :: String -> Task
-- getTaskFromRow ('T' : _ : xs) = (True, xs)
-- getTaskFromRow ('F' : _ : xs) = (False, xs)
--
-- getStringBehindRow :: String -> String
-- getStringBehindRow [] = ""
-- getStringBehindRow [x] = ""
-- getStringBehindRow (',' : xs) = xs
-- getStringBehindRow (_ : xs) = getStringBehindRow xs
--
-- getStringFromTaskList :: TaskList -> String
-- getStringFromTaskList [] = ""
-- getStringFromTaskList [task] = taskToString task
-- getStringFromTaskList (task : rest) = taskToString task ++ "," ++ getStringFromTaskList rest
--
-- taskToString :: Task -> String
-- taskToString (True, name) = "T;" ++ name
-- taskToString (False, name) = "F;" ++ name
--
-- writeTask :: TaskList -> IO ()
