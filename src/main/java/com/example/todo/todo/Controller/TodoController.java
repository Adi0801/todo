package com.example.todo.todo.Controller;

import com.example.todo.todo.DTO.TodoDTO;
import com.example.todo.todo.Service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService service;

    @PostMapping
    public ResponseEntity<TodoDTO> create(@Valid @RequestBody TodoDTO dto) {
        TodoDTO createdTodo = service.createTodo(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTodo);
    }

    @GetMapping
    public ResponseEntity<List<TodoDTO>> getAll() {
        List<TodoDTO> todos = service.getAllTodos();
        return ResponseEntity.ok(todos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoDTO> getById(@PathVariable Long id) {
        TodoDTO todo = service.getTodoById(id);
        return ResponseEntity.ok(todo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoDTO> update(@PathVariable Long id,
                          @Valid @RequestBody TodoDTO dto) {
        TodoDTO updatedTodo = service.updateTodo(id, dto);
        return ResponseEntity.ok(updatedTodo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteTodo(id);
        return ResponseEntity.ok("Todo deleted successfully");
    }
}
