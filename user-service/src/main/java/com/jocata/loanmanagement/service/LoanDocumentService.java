package com.jocata.loanmanagement.service;

import com.jocata.loanmanagement.dto.LoanDocumentDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface LoanDocumentService {
    void saveDocument(LoanDocumentDto dto, MultipartFile file) throws IOException;
}
