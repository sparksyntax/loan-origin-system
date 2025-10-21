package com.jocata.loanmanagement.serviceimpl;

import com.jocata.loanmanagement.dao.UserDao;
import com.jocata.loanmanagement.dto.UserDto;
import com.jocata.loanmanagement.entity.UserEntity;
import com.jocata.loanmanagement.service.UserService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public UserDto addUser(UserDto userDTO) {
        UserEntity user = modelMapper.map(userDTO, UserEntity.class);
        user.setCreatedAt(new Date());
        userDao.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDTO) {
        UserEntity existingUser = userDao.findById(id);
        if (existingUser == null) {
            throw new RuntimeException("User not found with id: " + id);
        }

        modelMapper.map(userDTO, existingUser);

        userDao.update(existingUser);
        return modelMapper.map(existingUser, UserDto.class);
    }

    @Override
    public String deleteUser(Long id) {
        UserEntity user = userDao.findById(id);
        if (user == null) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userDao.delete(user);
        return "User deleted successfully with id: " + id;
    }

    @Override
    public UserDto getUser(Long id) {
        UserEntity user = userDao.findById(id);
        if (user == null) {
            throw new RuntimeException("User not found with id: " + id);
        }
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userDao.findAll().stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());
    }
}
