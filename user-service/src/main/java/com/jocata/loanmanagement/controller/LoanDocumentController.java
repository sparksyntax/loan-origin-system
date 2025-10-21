package com.jocata.loanmanagement.controller;

import com.jocata.loanmanagement.dto.LoanDocumentDto;
import com.jocata.loanmanagement.service.LoanDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@RestController
@RequestMapping("/documents")
public class LoanDocumentController {

    @Autowired
    private LoanDocumentService loanDocumentService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadDocument(
            @RequestParam("loanId") Long loanId,
            @RequestParam("docType") String docType,
            @RequestParam("file") MultipartFile file) {

        try {
            LoanDocumentDto dto = new LoanDocumentDto();
            dto.setLoanId(loanId);
            dto.setDocType(docType);
            dto.setUploadedAt(new Date());

            loanDocumentService.saveDocument(dto, file);

            return ResponseEntity.ok("File uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Upload failed: " + e.getMessage());
        }
    }
}
