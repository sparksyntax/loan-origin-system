package com.jocata.loanmanagement.serviceimpl;

import com.jocata.loanmanagement.dto.LoanDocumentDto;
import com.jocata.loanmanagement.entity.LoanDocumentEntity;
import com.jocata.loanmanagement.service.LoanDocumentService;
import com.jocata.loanmanagement.dao.LoanDocumentDao;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class LoanDocumentServiceImpl implements LoanDocumentService {

    private static final String UPLOAD_DIR = "C:/Users/<YourUsername>/Downloads/loan_docs/";

    @Autowired
    private LoanDocumentDao loanDocumentDao;

    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public void saveDocument(LoanDocumentDto dto, MultipartFile file) throws IOException {

        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String filename = file.getOriginalFilename();
        Path filePath = uploadPath.resolve(filename);
        file.transferTo(filePath.toFile());

        dto.setFilePath(filePath.toString());

        LoanDocumentEntity entity = modelMapper.map(dto, LoanDocumentEntity.class);
        loanDocumentDao.save(entity);
    }
}
