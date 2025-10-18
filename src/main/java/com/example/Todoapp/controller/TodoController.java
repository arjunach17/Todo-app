package com.example.Todoapp.controller;


import com.example.Todoapp.models.Task;
import com.example.Todoapp.service.TodoService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/todo")
public class TodoController {

    private TodoService todoService;

    @Autowired
    public TodoController(TodoService todoService){
        this.todoService=todoService;
    }

    @GetMapping
    public String getAllTask(Model model){
        List<Task> tasks=todoService.findAll();
        model.addAttribute("tasks",tasks);
        return "tasks";
    }

    @PostMapping()
    public String saveTask(@RequestParam String taskName){
        todoService.saveTask(taskName);
        return "redirect:/todo";
    }

    @GetMapping("/id/{myid}")
    public String deleteById(@PathVariable ObjectId myid){
        todoService.deleteById(myid);
        return "redirect:/todo";
    }
    @GetMapping("/id/toggle/{myid}")
    public String toggleById(@PathVariable ObjectId myid){
        todoService.toggle(myid);
        return "redirect:/todo";
    }



}
