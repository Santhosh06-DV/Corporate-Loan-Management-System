package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@Service
public class LoanService {

    @Autowired
    private LoanRepo loanRepo;

    public Loan saveLoan(Loan loan) {
        return loanRepo.save(loan);
    }

    public List<Loan> getAllLoans() {
        return loanRepo.findAll();
    }

    public Loan getLoanById(Long id) {
        return loanRepo.findById(id).orElse(null);
    }

    public Loan updateLoan(Long id, Loan loan) {
        Loan existingLoan = loanRepo.findById(id).orElse(null);
        if (existingLoan != null) {
            existingLoan.setLoanAmount(loan.getLoanAmount());
            existingLoan.setInterestRate(loan.getInterestRate());
            existingLoan.setTenureMonths(loan.getTenureMonths());
            existingLoan.setStatus(loan.getStatus());
            existingLoan.setCustomer(loan.getCustomer());
            existingLoan.setLoanType(loan.getLoanType());
            return loanRepo.save(existingLoan);
        }
        return null;
    }

    public List<Loan> getLoansByStatus(String status) {
        return loanRepo.findByStatus(status);
    }
}