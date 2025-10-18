package com.example.Todoapp.service;

import com.example.Todoapp.models.Task;
import com.example.Todoapp.repository.TodoRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;
    @Autowired
    public TodoService(TodoRepository todoRepository){
        this.todoRepository=todoRepository;
    }


    public List<Task> findAll() {
        return todoRepository.findAll();
    }

    public void saveTask(String taskName) {
        Task tasknew =new Task();
        tasknew.setTaskName(taskName);
        tasknew.setIsCompleted(false);
        todoRepository.save(tasknew);

    }

    public void deleteById(ObjectId myid) {
        todoRepository.deleteById(myid);
    }
    public void toggle(ObjectId myid){
        Task totoggle=todoRepository.findById(myid).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        totoggle.setIsCompleted(true);
        todoRepository.save(totoggle);
    }
}
