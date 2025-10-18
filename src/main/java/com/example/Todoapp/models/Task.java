package com.example.Todoapp.models;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "task_entries")
@Data
@NoArgsConstructor
public class Task {

    @Id
    private ObjectId taskId;

    @NonNull
    private String taskName;

    @NonNull
    private Boolean isCompleted;
}
