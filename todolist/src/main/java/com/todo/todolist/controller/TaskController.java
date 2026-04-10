package com.todo.todolist.controller;

import com.todo.todolist.dto.TaskRequestDTO;
import com.todo.todolist.dto.UserRequestDTO;
import com.todo.todolist.entiryModel.Task;
import com.todo.todolist.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/task")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<?> addTask(@Valid @RequestBody TaskRequestDTO req) {
        return ResponseEntity.ok(taskService.saveTask(req));
    }

    @GetMapping
    public ResponseEntity<?> getAllTasks() {
        return ResponseEntity.ok(taskService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@Valid @PathVariable Long id) {
        return ResponseEntity.ok(taskService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTaskById(@Valid @PathVariable Long id) {
        return ResponseEntity.ok(taskService.deleteById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@Valid @PathVariable Long id, @RequestBody Task task) {
        return ResponseEntity.ok(taskService.updateById(id, task));
    }
}
