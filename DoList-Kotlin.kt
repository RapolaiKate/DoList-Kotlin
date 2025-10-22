import java.io.File

fun main() {

    val fileName = "tasks.txt"
    val tasks = mutableMapOf<String, Boolean>() //false = pending, true= done

    //Load task from file if it exists
    val file = File(fileName)
    if (file.exists()) {
        file.forEachLine { line ->
            val parts = line.split("::")
            if (parts.size == 2) {
                val task = parts[0]
                val done = parts[1].toBoolean()
                tasks[task] = done
            }
        }
    }

    // Start a loop for the menu
    while (true) {
        println("\n To-Do List Menu")
        println("1. Add task")
        println("2. View tasks")
        println("3. Remove task")
        println("4. Mark task as done")
        println("5. Exit")
        println("Choose an option: ")

        //  Read user input
        val choice = readLine()!!.toInt()

        // Start Condition
        when (choice) {
            1 -> {
                print("Enter new task: ")

                val task = readLine()!!.trim()
                if (task.isEmpty()) {
                    println("Task cannot be empty!")
                } else if (tasks.containsKey(task)) {
                    println("Task already exists!")
                } else {
                    tasks[task.capitalize()] = false
                    println("Task added successfully!")
                }
            }
            2 -> {
                println("\nYour tasks:")
                if (tasks.isEmpty()) {
                    println("No tasks yet. ")
                } else {
                    // Sort tasks: pending first, done later
                    val sortedTask = tasks.entries.sortedWith(compareBy ({ it.value },  { it.key }))
                    for ((index, entry) in sortedTask.withIndex()){
                        val status = if (entry.value) "Done" else "pending"
                        println("${index +1}.${entry.key}[$status]")
                    }
                }
            }

            3 -> {
                print("Enter task name to remove: ")
                val taskToRemove = readLine()!!.trim()
                if (tasks.remove(taskToRemove.capitalize()) != null) {
                    println(" Task removed successfully!")
                } else {
                    println(" Task not found.")
                }
            }

            4 -> {
                print("Enter task name to mark as done: ")
                val taskToMark = readLine()!!.trim()
                if (tasks.containsKey(taskToMark.capitalize())) {
                    tasks[taskToMark.capitalize()] = true
                    println("Task marked as done!")
                } else {
                    println("Task not found.")
                }
            }

            5 -> {
                // Save task to file
                file.printWriter().use { out ->
                    for ((task, done) in tasks) {
                        out.println("$task::$done")
                    }
                }
                println("Tasks saved. Goodbye!")
                break
            }

            else -> println("Invalid option, please try again.")
        }
    }
}


