package com.outbell.test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TodoService {

    // Static list to hold the items, shared across all instances
    private static List<Todo> todos = new ArrayList<>();
    private static int nextId = 1;

    // Initialize with some sample data
    static {
        addTodo("Complete Maven setup", LocalDate.now());
        addTodo("Write Jenkinsfile", LocalDate.now().plusDays(1));
        addTodo("Deploy to Tomcat", LocalDate.now().plusWeeks(1));
        
        // Mark one as completed for demonstration
        todos.get(0).setCompleted(true); 
    }
    
    // Private method to safely add a new todo and manage the ID
    private static void addTodo(String description, LocalDate dueDate) {
        Todo newTodo = new Todo(nextId++, description, dueDate);
        todos.add(newTodo);
    }

    /**
     * Retrieves all To-Do items.
     * @return A list of all Todo objects.
     */
    public List<Todo> getAllTodos() {
        // Return a copy of the list to prevent direct modification
        return new ArrayList<>(todos);
    }
    
    /**
     * Finds a Todo item by its ID.
     * @param id The ID of the Todo item.
     * @return The Todo item, or null if not found.
     */
    public Todo findTodoById(int id) {
        for (Todo todo : todos) {
            if (todo.getId() == id) {
                return todo;
            }
        }
        return null;
    }
}