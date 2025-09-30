package com.kanha.TodoList.service;

import com.kanha.TodoList.dto.TaskDto;
import com.kanha.TodoList.exception.TaskNotFoundException;
import com.kanha.TodoList.mappers.TaskMapper;
import com.kanha.TodoList.model.Task;
import com.kanha.TodoList.repository.TaskRepository;
import com.kanha.TodoList.service.Interface.TaskServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskService implements TaskServiceInterface {

    @Autowired
    private TaskRepository repo;

    @Autowired
    private TaskMapper taskMapper;

//    public TaskService(TaskRepository repo, TaskMapper taskMapper) {
//        this.repo = repo;
//        this.taskMapper = taskMapper;
//    }

    // insert new data
    public ResponseEntity<String> save(Task task) {
        try {
            repo.save(task);
            return new ResponseEntity<>("Saved", HttpStatus.CREATED);
        }
        catch (Exception e){
           return new ResponseEntity<>(e.getMessage()+"Missing title", HttpStatus.BAD_REQUEST);
        }
    }

    //updating tasks
    public void updateTaskById(Task task, Long id) {
        Optional<Task> task1 = repo.findById(id);

        Task task2 = task1.get();
        task2.setTitle(task.getTitle());
        task2.setDescription(task.getDescription());
        task2.setStatus(task.getStatus());
        repo.save(task2);
    }

    //retrieve all the data
    public ResponseEntity<List<Task>> getAll() {
        try {
            List<Task> tasks = repo.findAll(); //here I get task also its sensitive data
            List<TaskDto> taskDto = tasks.stream().map(taskMapper::toDto).toList();
            return new ResponseEntity<>(tasks, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //deleting the tasks
    public ResponseEntity<String> deleteById(Long id) {
        try {
            repo.deleteById(id);
            return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    //getting tasks by id
    public ResponseEntity<Task> getById(Long id) {
        try {
            return new ResponseEntity<>(repo.findById(id).orElseThrow(() -> new TaskNotFoundException(id)), HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}
