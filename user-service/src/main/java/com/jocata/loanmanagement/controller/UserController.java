package com.jocata.loanmanagement.controller;

import com.jocata.loanmanagement.dto.UserDto;
import com.jocata.loanmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/createUser")
    public UserDto addUser(@RequestBody UserDto userDTO) {
        return userService.addUser(userDTO);
    }

    @PutMapping("/updateUser/{id}")
    public UserDto updateUser(@PathVariable Long id, @RequestBody UserDto userDTO) {
        return userService.updateUser(id, userDTO);
    }

    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully with id: " + id;
    }

    @GetMapping("/getUser/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @GetMapping("/allAllUsers")
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }
}
