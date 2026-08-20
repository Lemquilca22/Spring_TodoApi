package com.todolist.todo_api.service;

import com.todolist.todo_api.dto.TodoRequest;
import com.todolist.todo_api.dto.TodoResponse;
import com.todolist.todo_api.model.Todo;
import com.todolist.todo_api.model.User;
import com.todolist.todo_api.repository.TodoRepository;
import com.todolist.todo_api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoService {

    private final TodoRepository todoRepository;
    private final UserRepository userRepository;

    public TodoService(TodoRepository todoRepository, UserRepository userRepository) {
        this.todoRepository = todoRepository;
        this.userRepository = userRepository;
    }

    // 1. Obtener todas las tareas del usuario autenticado
    public List<TodoResponse> getTodosByUser(String userEmail) {
        User user = getUserByEmail(userEmail);
        return todoRepository.findByUser(user)
                .stream()
                .map(TodoResponse::new) // Convierte cada Todo a TodoResponse
                .collect(Collectors.toList());
    }

    // 2. Crear una nueva tarea vinculada al usuario
    public TodoResponse createTodo(TodoRequest request, String userEmail) {
        User user = getUserByEmail(userEmail);
        Todo todo = new Todo(request.getTitle(), request.getDescription(), user);
        Todo savedTodo = todoRepository.save(todo);
        return new TodoResponse(savedTodo);
    }

    // 3. Marcar como completada/incompleta (Toggle)
    public TodoResponse toggleTodoStatus(Long id, String userEmail) {
        Todo todo = getTodoIfOwnedByUser(id, userEmail);
        todo.setCompleted(!todo.isCompleted());
        return new TodoResponse(todoRepository.save(todo));
    }

    // 4. Eliminar una tarea
    public void deleteTodo(Long id, String userEmail) {
        Todo todo = getTodoIfOwnedByUser(id, userEmail);
        todoRepository.delete(todo);
    }

    // --- Métodos de apoyo ---

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    private Todo getTodoIfOwnedByUser(Long id, String email) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        // Regla de seguridad: ¿La tarea le pertenece al usuario que la solicita?
        if (!todo.getUser().getEmail().equals(email)) {
            throw new RuntimeException("No tienes permiso para acceder a esta tarea");
        }
        return todo;
    }
}