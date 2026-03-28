package com.cg.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.entity.Loan;
import com.cg.exceptions.InvalidLoanAmountException;
import com.cg.exceptions.DuplicateLoanApplicationException;
import com.cg.exceptions.LoanNotFoundException;
import com.cg.repo.LoanRepo;

@Service
public class LoanServiceImpl implements LoanService {

    @Autowired
    private LoanRepo repo;

    @Override
    public Loan createLoan(Loan loan) {

        if (loan.getLoanAmount() <= 0 || loan.getLoanAmount() > 5000000) {
            throw new InvalidLoanAmountException(
                    "Loan amount must be between 1 and 5000000");
        }

        Loan existing = repo.findByApplicantNameAndStatus(
                loan.getApplicantName(), "PENDING");

        if (existing != null) {
            throw new DuplicateLoanApplicationException(
                    "Applicant already has a pending loan");
        }

        loan.setStatus("PENDING");

        Loan saved = repo.save(loan);

        return saved;
    }

    @Override
    public List<Loan> getAllLoans() {
        return repo.findAll();
    }

    @Override
    public Loan getLoanById(Long id) {

        Optional<Loan> opt = repo.findById(id);

        if (opt.isPresent()) {
            return opt.get();
        }

        throw new LoanNotFoundException("Loan not found for id " + id);
    }

    @Override
    public Loan updateLoanStatus(Long id, String status) {

        Optional<Loan> opt = repo.findById(id);

        if (opt.isPresent()) {
            Loan loan = opt.get();
            loan.setStatus(status.toUpperCase());
            return repo.save(loan);
        }

        throw new LoanNotFoundException("Loan not found for id " + id);
    }
}