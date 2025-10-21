package com.jocata.loanmanagement.daoimpl;

import com.jocata.loanmanagement.dao.LoanDecisionDao;
import com.jocata.loanmanagement.entity.LoanDecisionEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
@Transactional
public class LoanDecisionDaoImpl implements LoanDecisionDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(LoanDecisionEntity decision) {
        if (decision.getDecisionId() == null) {
            entityManager.persist(decision);
        } else {
            entityManager.merge(decision);
        }
    }

    @Override
    public LoanDecisionEntity findById(Long id) {
        return entityManager.find(LoanDecisionEntity.class, id);
    }

    @Override
    public List<LoanDecisionEntity> findAll() {
        return entityManager
                .createQuery("SELECT d FROM LoanDecisionEntity d", LoanDecisionEntity.class)
                .getResultList();
    }

    @Override
    public void delete(Long id) {
        LoanDecisionEntity entity = entityManager.find(LoanDecisionEntity.class, id);
        if (entity != null) {
            entityManager.remove(entity);
        }
    }
}
