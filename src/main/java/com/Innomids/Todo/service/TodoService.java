package com.Innomids.Todo.service;


import com.Innomids.Todo.TodoApplication;
import com.Innomids.Todo.entity.TodoEntry;
import com.Innomids.Todo.repository.TodoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    @Autowired
    private TodoRepo todoRepo;
    public TodoEntry createTodo(TodoEntry todo) {
        return todoRepo.save(todo);
    }

    public List<TodoEntry> getAll(){
        return todoRepo.findAll();
    }
    public Optional<TodoEntry> getById(int id){
        return todoRepo.findById(id);  //Optional<TodoEntry> data -> it will return data -> else it will handle null pointer exception
    }
    public void deleteById(int id){
       TodoEntry todo = todoRepo.getById(id);
         todoRepo.delete(todo);
    }
    public TodoEntry updateTodo(int id,TodoEntry updatedtodo){
        TodoEntry todo = todoRepo.getById(id);
         todo.setName(updatedtodo.getName());
return todoRepo.save(todo);
    }

}
