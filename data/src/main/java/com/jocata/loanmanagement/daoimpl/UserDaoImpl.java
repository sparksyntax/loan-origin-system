package com.jocata.loanmanagement.daoimpl;

import com.jocata.loanmanagement.dao.UserDao;
import com.jocata.loanmanagement.entity.UserEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(UserEntity user) {
        entityManager.persist(user);
    }

    @Override
    public void update(UserEntity user) {
        entityManager.merge(user);
    }

    @Override
    public void delete(UserEntity user) {
        UserEntity managed = entityManager.contains(user) ? user : entityManager.merge(user);
        entityManager.remove(managed);
    }

    @Override
    public UserEntity findById(Long id) {
        return entityManager.find(UserEntity.class, id);
    }

    @Override
    public List<UserEntity> findAll() {
        return entityManager.createQuery("FROM UserEntity", UserEntity.class).getResultList();
    }
}
