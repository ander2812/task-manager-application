package com.taskmanager.task.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.taskmanager.task.Dtos.TaskStatusDto;
import com.taskmanager.task.model.TaskStatus;
import com.taskmanager.task.repository.TaskStatusRepository;

@Service
public class TaskStatusServiceImp implements ITaskStatusService {

    private final TaskStatusRepository taskStatusRepository;

    public TaskStatusServiceImp(TaskStatusRepository taskStatusRepository) {
        this.taskStatusRepository = taskStatusRepository;
    }

    @Override
    @Transactional
    public TaskStatusDto createTaskStatus(TaskStatusDto taskStatusDto) {
        TaskStatus taskStatus = new TaskStatus();
        taskStatus.setStatusName(taskStatusDto.getStatusName());
        TaskStatus savedStatus = taskStatusRepository.save(taskStatus);
        return convertToDto(savedStatus);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskStatusDto> getAllTaskStatus() {
        return taskStatusRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TaskStatusDto> getTaskStatusById(Integer statusId) {
        return taskStatusRepository.findById(statusId)
                .map(this::convertToDto);
    }

    private TaskStatusDto convertToDto(TaskStatus taskStatus) {
        TaskStatusDto dto = new TaskStatusDto();
        dto.setStatusId(taskStatus.getStatusId());
        dto.setStatusName(taskStatus.getStatusName());
        return dto;
    }
}
