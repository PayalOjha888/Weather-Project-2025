package com.kanha.TodoList.mappers.impl;

import com.kanha.TodoList.dto.TaskDto;
import com.kanha.TodoList.mappers.TaskMapper;
import com.kanha.TodoList.model.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {

    //it returns the sensitive data by not passing password
    @Override
    public Task fromDto(TaskDto taskDto) {
        return new Task(
                taskDto.id(),
                taskDto.title(),
                taskDto.description(),
                taskDto.status(),
                taskDto.createdAt()
        );
    }

    //to Dto we need to pass the password
    @Override
    public TaskDto toDto(Task task) {
        //and we are not getting/opening the password or sensitive info here
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt()
        );
    }
}
