package com.jocata.loanmanagement.daoimpl;

import com.jocata.loanmanagement.dao.LoanApplicationDao;
import com.jocata.loanmanagement.entity.LoanApplicationEntity;
import com.jocata.loanmanagement.entity.UserEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class LoanApplicationDaoImpl implements LoanApplicationDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(LoanApplicationEntity loanApplication) {
        if (loanApplication.getApplicant() == null && loanApplication.getApplicant() != null) {
            UserEntity user = entityManager.find(UserEntity.class, loanApplication.getApplicant().getUserId());
            if (user == null) {
                throw new IllegalArgumentException("User not found for applicantId");
            }
            loanApplication.setApplicant(user);
        }

        if (loanApplication.getLoanId() == null) {
            entityManager.persist(loanApplication);
        } else {
            entityManager.merge(loanApplication);
        }
    }

    @Override
    public LoanApplicationEntity findById(Long id) {
        return entityManager.find(LoanApplicationEntity.class, id);
    }

    @Override
    public List<LoanApplicationEntity> findAll() {
        return entityManager
                .createQuery("SELECT l FROM LoanApplicationEntity l", LoanApplicationEntity.class)
                .getResultList();
    }

    @Override
    public void delete(Long id) {
        LoanApplicationEntity loan = entityManager.find(LoanApplicationEntity.class, id);
        if (loan != null) {
            entityManager.remove(loan);
        }
    }
}
