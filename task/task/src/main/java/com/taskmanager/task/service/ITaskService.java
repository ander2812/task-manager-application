package com.taskmanager.task.service;

import java.util.List;
import java.util.Optional;

import com.taskmanager.task.Dtos.TaskDto;

public interface ITaskService {

    TaskDto createTask(TaskDto taskDto);

    List<TaskDto> getAllTasks();

    Optional<TaskDto> getTaskById(Integer taskId);

    TaskDto updateTask(Integer taskId, TaskDto taskDto);

    void deleteTask(Integer taskId);
}
