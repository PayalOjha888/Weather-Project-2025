package com.kanha.TodoList.controller;

import com.kanha.TodoList.dto.TaskDto;
import com.kanha.TodoList.model.Task;
import com.kanha.TodoList.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin("http://localhost:3000")
public class ApiResponse {

    private final TaskService service;

    public ApiResponse(TaskService service) {
        this.service = service;
    }

    @PostMapping("tasks")
    public ResponseEntity<String> addTasks(@RequestBody Task task) {
        return service.save(task);
    }

    @GetMapping("tasks")
    public ResponseEntity<List<Task>> getAll(){
        return service.getAll();
    }

    //update the task
    @PutMapping("tasks/{id}")
    public void updateTasks(@PathVariable Long id, @RequestBody Task task){
        service.updateTaskById(task, id);
    }

    //delete the task
    @DeleteMapping("tasks/{id}")
    public String deleteSingleTasksById(@PathVariable Long id) {
        service.deleteById(id);
        return "Deleted";
    }

    //get a single task by id
    @GetMapping("tasks/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
        return service.getById(id);
    }
}
