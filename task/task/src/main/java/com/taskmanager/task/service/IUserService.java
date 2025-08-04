package com.taskmanager.task.service;

import com.taskmanager.task.model.User;
import com.taskmanager.task.Dtos.UserDto;
import java.util.List;
import java.util.Optional;


public interface IUserService {

    UserDto createUser(UserDto userDto);

    List<UserDto> getAllUsers();

    Optional<UserDto> getUserById(Integer userId);

    UserDto updateUser(Integer userId, UserDto userDto);

    void deleteUser(Integer userId);
}
