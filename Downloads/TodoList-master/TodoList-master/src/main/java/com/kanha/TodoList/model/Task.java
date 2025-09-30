package com.kanha.TodoList.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="tasks")
public class Task {
    @Id
    @GeneratedValue
    private Long id;

    @NotNull
    @Size(message = "Title must field properly")
    private String title;

    @Size(max = 500, message = "Description can't exceed 150 Characters")
    private String description;

    /*
    * You’re using Status status = Status.PENDING; → good practice 👍
    * But JPA doesn’t know how to store enums unless you tell it.
    * Without annotation, it stores the ordinal (0,1,2...) → risky if enum order changes.
    * ✅ Use @Enumerated(EnumType.STRING) to save enum name (like "PENDING").
    */
    @NotNull
    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    private LocalDateTime createdAt = LocalDateTime.now();

    //it runs before inserting something on the DB
    @PrePersist
    private void setDefaultsEveryTime(){
        this.createdAt = LocalDateTime.now();

        if(status == null)
            status = Status.PENDING;
    }
}
