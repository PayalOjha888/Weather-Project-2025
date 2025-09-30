package com.kanha.TodoList.mappers;

import com.kanha.TodoList.dto.TaskDto;
import com.kanha.TodoList.model.Task;

public interface TaskMapper {

    //getting the sensitive data
    public Task fromDto(TaskDto taskDto);

    //getting the secured data without sensitive info
    public TaskDto toDto(Task task);
}
