package com.jocata.loanmanagement.serviceimpl;

import com.jocata.loanmanagement.dao.ApplicantDetailDao;
import com.jocata.loanmanagement.dto.ApplicantDetailDto;
import com.jocata.loanmanagement.entity.ApplicantDetailEntity;
import com.jocata.loanmanagement.service.ApplicantDetailService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicantDetailServiceImpl implements ApplicantDetailService {

    @Autowired
    private ApplicantDetailDao applicantDetailDao;

    private ModelMapper modelMapper = new ModelMapper();

    @Override
    public ApplicantDetailDto saveApplicantDetail(ApplicantDetailDto applicantDetailDto) {
        ApplicantDetailEntity entity = modelMapper.map(applicantDetailDto, ApplicantDetailEntity.class);
        applicantDetailDao.save(entity);
        return modelMapper.map(entity, ApplicantDetailDto.class);
    }

    @Override
    public ApplicantDetailDto getApplicantDetailById(Long id) {
        ApplicantDetailEntity entity = applicantDetailDao.findById(id);
        return entity != null ? modelMapper.map(entity, ApplicantDetailDto.class) : null;
    }

    @Override
    public List<ApplicantDetailDto> getAllApplicantDetails() {
        return applicantDetailDao.findAll()
                .stream()
                .map(entity -> modelMapper.map(entity, ApplicantDetailDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteApplicantDetail(Long id) {
        applicantDetailDao.delete(id);
    }
}
