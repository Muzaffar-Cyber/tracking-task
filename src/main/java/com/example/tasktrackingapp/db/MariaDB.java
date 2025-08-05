package com.example.tasktrackingapp.db;

import com.example.tasktrackingapp.domain.Task;
import com.example.tasktrackingapp.domain.TaskList;
import com.example.tasktrackingapp.dto.TaskDto;
import com.example.tasktrackingapp.dto.TaskListDto;

import java.util.*;

public class MariaDB {
    private static MariaDB instance = null;
    private final Map<UUID, TaskList> taskListMap = new HashMap<>();

    private MariaDB() {
    }

    public static MariaDB getInstance() {
        if (instance == null) {
            instance = new MariaDB();
            return instance;
        }
        return instance;
    }


    public UUID createTaskList(TaskListDto taskListDto) {
        TaskList taskList = new TaskList();
        taskList.setId(UUID.randomUUID());
        taskList.setDescription(taskList.getDescription());
        taskList.setTitle(taskList.getTitle());
        taskList.setTasks(new ArrayList<>());
        taskListMap.put(taskList.getId(), taskList);
        return taskList.getId();
    }

    public List<TaskListDto> getTaskLists() {
        List<TaskListDto> taskLists = new ArrayList<>();
        for (UUID id : taskListMap.keySet()) {
            TaskList taskList = taskListMap.get(id);
            TaskListDto taskListDto = new TaskListDto();
            taskListDto.setTitle(taskList.getTitle());
            taskListDto.setDescription(taskList.getDescription());
            taskLists.add(taskListDto);
        }
        return taskLists;

    }

    public UUID updateTaskList(UUID id, TaskListDto taskListDto) {
        TaskList taskList = taskListMap.get(id);
        if (taskList != null) {
            taskList.setDescription(taskListDto.getDescription());
            taskList.setTitle(taskListDto.getTitle());
            return taskList.getId();
        }

        throw new IllegalArgumentException("Task list not found");
    }

    public UUID deleteTaskList(UUID id) {
        TaskList taskList = taskListMap.get(id);
        if (taskList != null) {
            taskListMap.remove(id);
            return taskList.getId();
        }
        throw new IllegalArgumentException(String.format("Task list by %s id not found", id));
    }


    public List<Task> getTasks(UUID taskListId) {
        return taskListMap.get(taskListId).getTasks();
    }

    public UUID createTask(TaskDto taskDto) {
        Task task = new Task();
        task.setId(UUID.randomUUID());
        task.setDescription(taskDto.getDescription());
        task.setTitle(taskDto.getTitle());
        task.setDueDate(taskDto.getDueDate());
        task.setTaskPriority(taskDto.getTaskPriority());


        TaskList taskList = taskListMap.get(taskDto.getTaskListId());
        taskList.getTasks().add(task);
        return task.getId();
    }


    public UUID updateTask(UUID id, TaskDto taskDto) {
        for (TaskList taskList : taskListMap.values()) {
            for (Task task : taskList.getTasks()) {
                if (task.getId().equals(id)) {
                    task.setId(UUID.randomUUID());
                    task.setDescription(taskDto.getDescription());
                    task.setTitle(taskDto.getTitle());
                    task.setDueDate(taskDto.getDueDate());
                    task.setTaskPriority(taskDto.getTaskPriority());
                    return id;
                }
            }
        }
        throw new IllegalArgumentException(String.format("Task with %s id not found", id));
    }

    public UUID deleteTask(UUID uuid) {
        for (TaskList taskList : taskListMap.values()) {
            for (Task task : taskList.getTasks()) {
                if (task.getId().equals(uuid)) {
                    taskList.getTasks().remove(task);
                    return uuid;
                }
            }
        }
        throw new IllegalArgumentException(String.format("Task with %s id not found", uuid));
    }
}