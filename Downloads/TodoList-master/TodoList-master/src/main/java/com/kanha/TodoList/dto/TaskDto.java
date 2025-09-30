package com.kanha.TodoList.dto;

import com.kanha.TodoList.model.Status;

import java.time.LocalDateTime;

public record TaskDto(
        Long id,
        String title,
        String description,
        Status status,
        LocalDateTime createdAt
) {}
//immutable class