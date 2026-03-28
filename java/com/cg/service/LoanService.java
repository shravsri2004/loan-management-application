package com.cg.service;

import java.util.List;
import com.cg.entity.Loan;

public interface LoanService {

    public Loan createLoan(Loan loan);

    public List<Loan> getAllLoans();

    public Loan getLoanById(Long id);

    public Loan updateLoanStatus(Long id, String status);
}