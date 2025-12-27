package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;

@Service
public class LoanTypeService {

    @Autowired
    private LoanTypeRepo loanTypeRepo;

    public LoanType saveLoanType(LoanType loanType) {
        return loanTypeRepo.save(loanType);
    }

    public List<LoanType> getAllLoanTypes() {
        return loanTypeRepo.findAll();
    }

    public LoanType getLoanTypeById(Long id) {
        return loanTypeRepo.findById(id).orElse(null);
    }

    public LoanType updateLoanType(Long id, LoanType loanType) {
        LoanType existingLoanType = loanTypeRepo.findById(id).orElse(null);
        if (existingLoanType != null) {
            existingLoanType.setTypeName(loanType.getTypeName());
            existingLoanType.setDescription(loanType.getDescription());
            existingLoanType.setInterestRate(loanType.getInterestRate());
            return loanTypeRepo.save(existingLoanType);
        }
        return null;
    }
}