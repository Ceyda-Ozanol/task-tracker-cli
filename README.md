# Task Tracker CLI

A simple command-line based Task Tracker application written in Java.  
This project allows you to manage tasks with features such as adding, updating, deleting, marking tasks with statuses, and listing tasks.  

📌 Project URL: [https://roadmap.sh/projects/task-tracker](https://roadmap.sh/projects/task-tracker)

---

## Features

- Add new tasks  
- Update task descriptions  
- Delete tasks  
- Mark tasks as **todo**, **in-progress**, or **done**  
- List all tasks  
- List tasks filtered by status  

---

## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/Ceyda-Ozanol/task-tracker-cli.git
   cd task-tracker-cli

2. Compile the project:
javac Main.java

---

## Usage
- Add a new task
java Main add "Buy groceries"

- Output:
Task added successfully (ID: 1)

- Update a task
java Main update 1 "Buy groceries and cook dinner"

- Delete a task
java Main delete 1

- Mark a task as in-progress
java Main mark-in-progress 1

- Mark a task as done
java Main mark-done 1

- List all tasks
java Main list

- List tasks by status
java Main list todo
java Main list in-progress
java Main list done