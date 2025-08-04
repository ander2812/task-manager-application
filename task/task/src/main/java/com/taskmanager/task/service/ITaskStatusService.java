package com.taskmanager.task.service;

import java.util.List;
import java.util.Optional;

import com.taskmanager.task.Dtos.TaskStatusDto;


public interface ITaskStatusService {

    TaskStatusDto createTaskStatus(TaskStatusDto taskStatusDto);

    List<TaskStatusDto> getAllTaskStatus();

    Optional<TaskStatusDto> getTaskStatusById(Integer statusId);
}
