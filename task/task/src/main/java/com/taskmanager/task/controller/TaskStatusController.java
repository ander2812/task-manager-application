package com.taskmanager.task.controller;

import com.taskmanager.task.Dtos.TaskStatusDto;
import com.taskmanager.task.service.ITaskStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/task-status")
public class TaskStatusController {

    private final ITaskStatusService taskStatusService;

    @Autowired
    public TaskStatusController(ITaskStatusService taskStatusService) {
        this.taskStatusService = taskStatusService;
    }

    @PostMapping
    public ResponseEntity<TaskStatusDto> createTaskStatus(@RequestBody TaskStatusDto taskStatusDto) {
        TaskStatusDto createdStatus = taskStatusService.createTaskStatus(taskStatusDto);
        return new ResponseEntity<>(createdStatus, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusDto>> getAllTaskStatus() {
        List<TaskStatusDto> statuses = taskStatusService.getAllTaskStatus();
        return new ResponseEntity<>(statuses, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusDto> getTaskStatusById(@PathVariable Integer id) {
        Optional<TaskStatusDto> status = taskStatusService.getTaskStatusById(id);
        return status.map(statusDto -> new ResponseEntity<>(statusDto, HttpStatus.OK))
                     .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
