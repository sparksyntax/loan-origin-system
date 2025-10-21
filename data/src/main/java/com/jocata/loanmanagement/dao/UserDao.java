package com.jocata.loanmanagement.dao;

import com.jocata.loanmanagement.entity.UserEntity;
import java.util.List;

public interface UserDao {
    void save(UserEntity user);
    void update(UserEntity user);
    void delete(UserEntity user);
    UserEntity findById(Long id);
    List<UserEntity> findAll();
}
