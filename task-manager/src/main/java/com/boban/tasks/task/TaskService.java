package com.boban.tasks.task;

import com.boban.tasks.task.dto.CreateTaskRequest;
import com.boban.tasks.task.dto.UpdateTaskRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> findAll() {
        return repo.findAll();
    }

    public Task findById(long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
    }

    public Task create(CreateTaskRequest req) {
        Task t = new Task(req.getTitle(), req.getDescription(), req.isCompleted());
        return repo.save(t);
    }

    public Task update(long id, UpdateTaskRequest req) {
        Task existing = findById(id);
        existing.setTitle(req.getTitle());
        existing.setDescription(req.getDescription());
        existing.setCompleted(req.isCompleted());
        return repo.save(existing);
    }

    public void delete(long id) {
        Task existing = findById(id);
        repo.delete(existing);
    }
}
