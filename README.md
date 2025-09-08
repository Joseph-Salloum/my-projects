# TaskTracker CLI

<a href="https://roadmap.sh/projects/task-tracker" target="_blank">

A tiny, friendly command-line task manager written in Java.  
Add, update, delete, mark and list tasks from your terminal — tasks are saved to disk as JSON so your data persists between runs. This project includes a small custom `JsonParser` for serialization.

---

## What it does

- Create tasks with auto-incrementing IDs  
- Update a task’s description  
- Delete a task by ID  
- Mark tasks as **todo**, **in-progress**, or **done**  
- List all tasks, or list tasks filtered by status  
- Pretty-printed task details (created/updated timestamps)  
- Stores tasks in `./filesrepo/tasks.json` (file and folder are created automatically)

---

## Requirements

- Java 11+ (Java 17+ recommended)
- No external libraries required

---

## Quick start — compile & run

The project is already compiled, run this command to make sure you are in the right directory and then use the run command specified below:

```bash
cd <paste-the-path-to-TaskTrackerCLI-folder>
#example: cd "C:\Users\JOSEPH\Desktop\Programming Projects\Java Projects\TaskTrackerCLI"
```

### Run

```bash
java -cp out main.TaskTrackerApp <command> [arguments]
```

The app uses `tasks.json` inside a `filesrepo` directory in the current working directory (`./filesrepo/tasks.json`). The app will create that folder and file if they do not exist.

---

## Commands & examples

> The app prints a short credits block every time it starts.

### Add a task
```bash
java -cp out main.TaskTrackerApp add "Buy groceries"
# Output: Task added successfully (ID: 1)
```

### Update a task
```bash
java -cp out main.TaskTrackerApp update 1 "Buy groceries and cook dinner"
# Output: Task updated successfully.
```

### Delete a task
```bash
java -cp out main.TaskTrackerApp delete 1
# Output: Task deleted successfully.
```

### Mark a task
Supported commands: `mark-in-progress`, `mark-done`, `mark-todo`

```bash
java -cp out main.TaskTrackerApp mark-in-progress 2
# Output: Task status updated successfully.
```

```bash
java -cp out main.TaskTrackerApp mark-done 2
# Output: Task status updated successfully.
```

### List tasks
- List all:
```bash
java -cp out main.TaskTrackerApp list
```

- List filtered by status (`todo`, `in-progress`, `done`):
```bash
java -cp out main.TaskTrackerApp list todo
java -cp out main.TaskTrackerApp list in-progress
java -cp out main.TaskTrackerApp list done
```

### Clear all tasks (delete the stored file)
```bash
java -cp out main.TaskTrackerApp clear
# This deletes ./filesrepo/tasks.json and clears the in-memory list.
```

### Help
```bash
java -cp out main.TaskTrackerApp help
```

---

## Example session

1. Add two tasks:
```bash
java -cp out main.TaskTrackerApp add "Buy groceries"
java -cp out main.TaskTrackerApp add "Prepare slides for meeting"
```

2. List tasks:
```bash
java -cp out main.TaskTrackerApp list
```
You’ll see nicely formatted information per task: status, ID, description, created/updated timestamps.

3. Mark task 1 in-progress:
```bash
java -cp out main.TaskTrackerApp mark-in-progress 1
```

4. Update task 2:
```bash
java -cp out main.TaskTrackerApp update 2 "Prepare final slides and notes"
```

5. Delete task 1:
```bash
java -cp out main.TaskTrackerApp delete 1
```