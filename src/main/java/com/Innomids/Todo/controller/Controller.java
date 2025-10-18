package com.Innomids.Todo.controller;

import com.Innomids.Todo.entity.TodoEntry;
import com.Innomids.Todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/todo")
public class Controller {
    @Autowired
    private TodoService todoService;

//    @GetMapping("/findAll")
   // public Optional<TodoEntry> findEntry(@RequestBody TodoEntry todo){
     //   return todoService.getTodoEntry();
    //}


    @PostMapping("createTodo")
    public TodoEntry createTodo(@RequestBody TodoEntry todo) {
        return todoService.createTodo(todo);

    }

    @GetMapping("getAll")
    public List<TodoEntry> getAll(){
        return todoService.getAll();
    }

    @GetMapping("{id}")
    public Optional<TodoEntry> getById(@PathVariable int id){
        return todoService.getById(id);
    }

    @DeleteMapping("{id}")
    public boolean deleteById(@PathVariable int id){
         todoService.deleteById(id);
         return true;
    }

@PutMapping("/update/{id}")
    public TodoEntry updateTodo(@PathVariable int id,@RequestBody TodoEntry updatedTodo) {
        return todoService.updateTodo(id,updatedTodo);
}
}
