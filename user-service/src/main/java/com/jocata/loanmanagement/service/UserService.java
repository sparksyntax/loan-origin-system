package com.jocata.loanmanagement.service;

import com.jocata.loanmanagement.dto.UserDto;
import org.apache.catalina.User;

import java.util.List;

public interface UserService {
    public UserDto addUser(UserDto userDTO);
    public UserDto updateUser(Long id, UserDto userDTO);
    public String deleteUser(Long id);
    public UserDto getUser(Long id);
    public List<UserDto> getAllUsers();

}
