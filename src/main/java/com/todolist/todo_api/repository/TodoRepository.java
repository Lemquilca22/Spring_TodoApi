package com.todolist.todo_api.repository;

import com.todolist.todo_api.model.Todo;
import com.todolist.todo_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {

    // Método para filtrar únicamente las tareas del usuario autenticado
    List<Todo> findByUser(User user);
}