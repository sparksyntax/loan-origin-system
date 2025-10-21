package com.jocata.loanmanagement.daoimpl;

import com.jocata.loanmanagement.dao.ApplicantDetailDao;
import com.jocata.loanmanagement.entity.ApplicantDetailEntity;
import com.jocata.loanmanagement.entity.UserEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class ApplicantDetailDaoImpl implements ApplicantDetailDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(ApplicantDetailEntity applicantDetail) {
        // Ensure the linked user exists
        if (applicantDetail.getUser() == null && applicantDetail.getApplicantId() != null) {
            UserEntity user = entityManager.find(UserEntity.class, applicantDetail.getApplicantId());
            if (user == null) {
                throw new IllegalArgumentException("User not found for applicantId: " + applicantDetail.getApplicantId());
            }
            applicantDetail.setUser(user);
        }

        ApplicantDetailEntity existing = null;
        if (applicantDetail.getApplicantId() != null) {
            existing = entityManager.find(ApplicantDetailEntity.class, applicantDetail.getApplicantId());
        }

        if (existing == null) {
            entityManager.persist(applicantDetail);
        } else {
            existing.setDob(applicantDetail.getDob());
            existing.setAddress(applicantDetail.getAddress());
            existing.setCity(applicantDetail.getCity());
            existing.setState(applicantDetail.getState());
            existing.setPincode(applicantDetail.getPincode());
            existing.setPanNumber(applicantDetail.getPanNumber());
            existing.setAadhaarNumber(applicantDetail.getAadhaarNumber());
            existing.setEmploymentType(applicantDetail.getEmploymentType());
            existing.setAnnualIncome(applicantDetail.getAnnualIncome());
        }
    }


    @Override
    public ApplicantDetailEntity findById(Long id) {
        return entityManager.find(ApplicantDetailEntity.class, id);
    }

    @Override
    public List<ApplicantDetailEntity> findAll() {
        return entityManager
                .createQuery("SELECT a FROM ApplicantDetailEntity a", ApplicantDetailEntity.class)
                .getResultList();
    }

    @Override
    public void delete(Long id) {
        ApplicantDetailEntity entity = entityManager.find(ApplicantDetailEntity.class, id);
        if (entity != null) {
            entityManager.remove(entity);
        }
    }
}
