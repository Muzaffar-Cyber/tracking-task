package com.example.tasktrackingapp.controller;

import com.example.tasktrackingapp.db.MariaDB;
import com.example.tasktrackingapp.dto.TaskListDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class TaskListController {
    private final MariaDB db = MariaDB.getInstance();

    @GetMapping("tasks-list")
    public List<TaskListDto> getTaskListMap() {
        return db.getTaskLists();
    }

    @PostMapping("tasks-list")
    public UUID createTaskList(@RequestBody TaskListDto taskListDto) {
        return db.createTaskList(taskListDto);
    }

    @PutMapping("tasks-list/{id}")
    public UUID updateTaskList(@PathVariable UUID id ,@RequestBody TaskListDto taskListDto) {
        return db.updateTaskList(id,taskListDto);
    }

    @DeleteMapping("tasks-list/{id}")
    public UUID deleteTaskList(@PathVariable UUID id) {
        return db.deleteTaskList(id);
    }
}