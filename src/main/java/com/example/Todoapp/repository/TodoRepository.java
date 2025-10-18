package com.example.Todoapp.repository;

import com.example.Todoapp.models.Task;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TodoRepository extends MongoRepository<Task, ObjectId> {

}
