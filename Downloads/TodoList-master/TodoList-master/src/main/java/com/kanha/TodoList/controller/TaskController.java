package com.kanha.TodoList.controller;

import com.kanha.TodoList.model.Task;
import com.kanha.TodoList.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {

    @GetMapping("/")
    public String home() {
        return "hello Welcome to do list";
    }
}