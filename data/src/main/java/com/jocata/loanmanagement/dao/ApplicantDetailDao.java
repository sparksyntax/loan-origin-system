package com.jocata.loanmanagement.dao;

import com.jocata.loanmanagement.entity.ApplicantDetailEntity;
import java.util.List;

public interface ApplicantDetailDao {
    void save(ApplicantDetailEntity applicantDetail);
    ApplicantDetailEntity findById(Long id);
    List<ApplicantDetailEntity> findAll();
    void delete(Long id);
}
