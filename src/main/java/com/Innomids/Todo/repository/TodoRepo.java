package com.Innomids.Todo.repository;

import com.Innomids.Todo.entity.TodoEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepo extends JpaRepository<TodoEntry, Integer> {

}
