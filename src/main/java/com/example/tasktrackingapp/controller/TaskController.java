package com.example.tasktrackingapp.controller;

import com.example.tasktrackingapp.db.MariaDB;
import com.example.tasktrackingapp.domain.Task;
import com.example.tasktrackingapp.dto.TaskDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class TaskController {
    private final MariaDB db = MariaDB.getInstance();

    @GetMapping("tasks/{task-list-id}")
    public List<Task> getTasks(@PathVariable("task-list-id") UUID taskListId) {
        return db.getTasks(taskListId);
    }

    @PostMapping("task")
    public UUID createTask(@RequestBody TaskDto taskDto) {
        return db.createTask(taskDto);
    }

    @PutMapping("task/{task-id}")
    public UUID updateTask(TaskDto taskDto, @PathVariable("task-id") UUID uuid) {
        return db.updateTask(uuid, taskDto);
    }

    @DeleteMapping("task/{task-id}")
    public UUID deleteTask(@PathVariable("task-id") UUID uuid){
        return db.deleteTask(uuid);
    }
}
