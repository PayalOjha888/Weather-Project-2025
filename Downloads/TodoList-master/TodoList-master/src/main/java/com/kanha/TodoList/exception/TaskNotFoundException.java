package com.kanha.TodoList.exception;

public class TaskNotFoundException extends RuntimeException{
    //constructor
    public TaskNotFoundException(Long id){
        super("Task not found "+id);
    }
}
