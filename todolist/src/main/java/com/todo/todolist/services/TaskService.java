package com.todo.todolist.services;

import com.todo.todolist.dto.TaskRequestDTO;
import com.todo.todolist.dto.TaskResponseDTO;
import com.todo.todolist.entiryModel.Status;
import com.todo.todolist.entiryModel.Task;
import com.todo.todolist.entiryModel.User;
import com.todo.todolist.repository.TaskRepo;
import com.todo.todolist.repository.UserRepo;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepo taskRepo;
    private final UserRepo userRepo;

    public TaskService(TaskRepo taskRepo, UserRepo userRepo) {
        this.userRepo = userRepo;
        this.taskRepo = taskRepo;
    }

    public TaskResponseDTO saveTask(@Valid TaskRequestDTO req) {
        Task task = new Task(req);
        task.setName(req.getName());
        task.setDescription(req.getDescription());
        task.setCreatedDate(LocalDate.now());
        task.setStatus(Status.PENDING);

        User user = userRepo.getReferenceById(req.getIdUser());
        task.setUser(user);
        taskRepo.save(task);
        return new TaskResponseDTO(task);
    }

    public List<TaskResponseDTO> findAll() {
        List<Task> tasks = taskRepo.findAll();
        List<TaskResponseDTO> taskResponseDTO = new ArrayList<>();

        for (Task task : tasks) {
            taskResponseDTO.add(new TaskResponseDTO(task));
        }
        return taskResponseDTO;
    }
    public String updateById(Long id, Task task) {
        Optional<Task> isTask = taskRepo.findById(id);

        if (isTask.isPresent()) {
            Task t = isTask.get();
            t.setName(task.getName());
            t.setDescription(task.getDescription());
            t.setCreatedDate(task.getCreatedDate());
            taskRepo.save(t);
            return t.toString();
        } else {
            return "Task bnot found";
        }
    }
    public Optional<Task> getById(long id) {
        return Optional.ofNullable(taskRepo.findById(id));
    }

    public String deleteById(long id) {
        taskRepo.deleteById(id);
        if (!taskRepo.existsById(id)) {
            return "Deletado com sucesso!";
        } else {
            return "Task não deletada";
        }
    }
}
