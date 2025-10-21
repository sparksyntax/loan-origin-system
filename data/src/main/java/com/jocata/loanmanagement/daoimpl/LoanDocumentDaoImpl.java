package com.jocata.loanmanagement.daoimpl;

import com.jocata.loanmanagement.dao.LoanDocumentDao;
import com.jocata.loanmanagement.entity.LoanDocumentEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class LoanDocumentDaoImpl implements LoanDocumentDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(LoanDocumentEntity entity) {
        entityManager.persist(entity);
    }
}
