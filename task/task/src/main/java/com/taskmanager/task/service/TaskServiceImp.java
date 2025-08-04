package com.taskmanager.task.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.taskmanager.task.Dtos.TaskDto;
import com.taskmanager.task.Dtos.TaskStatusDto;
import com.taskmanager.task.Dtos.UserDto;
import com.taskmanager.task.model.Task;
import com.taskmanager.task.model.TaskStatus;
import com.taskmanager.task.model.User;
import com.taskmanager.task.repository.TaskRepository;
import com.taskmanager.task.repository.TaskStatusRepository;
import com.taskmanager.task.repository.UserRepository;

@Service
public class TaskServiceImp implements ITaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskStatusRepository taskStatusRepository;

    public TaskServiceImp(TaskRepository taskRepository, UserRepository userRepository, TaskStatusRepository taskStatusRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.taskStatusRepository = taskStatusRepository;
    }

    @Override
    @Transactional
    public TaskDto createTask(TaskDto taskDto) {
        Task task = new Task();
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setDueDate(taskDto.getDueDate());
        task.setCreatedAt(taskDto.getCreatedAt());

        User owner = userRepository.findById(taskDto.getOwner().getUserId())
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        task.setOwner(owner);

        if (taskDto.getAssignedTo() != null) {
            User assignedTo = userRepository.findById(taskDto.getAssignedTo().getUserId())
                    .orElseThrow(() -> new RuntimeException("Assigned user not found"));
            task.setAssignedTo(assignedTo);
        }

        TaskStatus status = taskStatusRepository.findById(taskDto.getStatus().getStatusId())
                .orElseThrow(() -> new RuntimeException("Status not found"));
        task.setStatus(status);

        Task savedTask = taskRepository.save(task);
        return convertToDto(savedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(t -> convertToDto((Task) t))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TaskDto> getTaskById(Integer taskId) {
        return taskRepository.findById(taskId)
                .map(t -> convertToDto((Task) t));
    }

    @Override
    @Transactional
    public TaskDto updateTask(Integer taskId, TaskDto taskDto) {
        return (TaskDto) taskRepository.findById(taskId)
                .map(task -> extracted(taskDto, (Task) task))
                .orElse(null); 
    }

    private TaskDto extracted(TaskDto taskDto, Task task) {
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setDueDate(taskDto.getDueDate());

        if (taskDto.getAssignedTo() != null) {
            User assignedTo = userRepository.findById(taskDto.getAssignedTo().getUserId())
                    .orElseThrow(() -> new RuntimeException("Assigned user not found"));
            task.setAssignedTo(assignedTo);
        }
        if (taskDto.getStatus() != null) {
            TaskStatus status = taskStatusRepository.findById(taskDto.getStatus().getStatusId())
                    .orElseThrow(() -> new RuntimeException("Status not found"));
            task.setStatus(status);
        }
        Task updatedTask = taskRepository.save(task);
        return convertToDto(updatedTask);
    }

    @Override
    @Transactional
    public void deleteTask(Integer taskId) {
        taskRepository.deleteById(taskId);
    }

    private TaskDto convertToDto(Task task) {
        TaskDto taskDto = new TaskDto();
        taskDto.setTaskId(task.getTaskId());
        taskDto.setTitle(task.getTitle());
        taskDto.setDescription(task.getDescription());
        taskDto.setDueDate(task.getDueDate());
        taskDto.setCreatedAt(task.getCreatedAt());

        UserDto ownerDto = new UserDto(task.getOwner().getUserId(), task.getOwner().getUsername(), task.getOwner().getEmail(), task.getOwner().getCreatedAt());
        taskDto.setOwner(ownerDto);

        if (task.getAssignedTo() != null) {
            UserDto assignedToDto = new UserDto(task.getAssignedTo().getUserId(), task.getAssignedTo().getUsername(), task.getAssignedTo().getEmail(), task.getAssignedTo().getCreatedAt());
            taskDto.setAssignedTo(assignedToDto);
        }

        TaskStatusDto statusDto = new TaskStatusDto(task.getStatus().getStatusId(), task.getStatus().getStatusName());
        taskDto.setStatus(statusDto);

        return taskDto;
    }
}
