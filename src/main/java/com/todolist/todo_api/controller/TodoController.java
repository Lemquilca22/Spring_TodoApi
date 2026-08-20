package com.todolist.todo_api.controller;

import com.todolist.todo_api.dto.TodoRequest;
import com.todolist.todo_api.dto.TodoResponse;
import com.todolist.todo_api.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // 1. Obtener todas las tareas del usuario autenticado (GET /todos)
    @GetMapping
    public ResponseEntity<List<TodoResponse>> getTodos(Authentication authentication) {
        String userEmail = authentication.getName();
        List<TodoResponse> todos = todoService.getTodosByUser(userEmail);
        return ResponseEntity.ok(todos);
    }

    // 2. Crear una nueva tarea (POST /todos)
    @PostMapping
    public ResponseEntity<TodoResponse> createTodo(
            @Valid @RequestBody TodoRequest request,
            Authentication authentication
    ) {
        String userEmail = authentication.getName();
        TodoResponse createdTodo = todoService.createTodo(request, userEmail);
        return new ResponseEntity<>(createdTodo, HttpStatus.CREATED);
    }

    // 3. Cambiar el estado completado/pendiente de una tarea (PATCH /todos/{id}/toggle)
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TodoResponse> toggleTodoStatus(
            @PathVariable Long id,
            Authentication authentication
    ) {
        String userEmail = authentication.getName();
        TodoResponse updatedTodo = todoService.toggleTodoStatus(id, userEmail);
        return ResponseEntity.ok(updatedTodo);
    }

    // 4. Eliminar una tarea (DELETE /todos/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(
            @PathVariable Long id,
            Authentication authentication
    ) {
        String userEmail = authentication.getName();
        todoService.deleteTodo(id, userEmail);
        return ResponseEntity.noContent().build(); // Devuelve HTTP 204 No Content
    }
}