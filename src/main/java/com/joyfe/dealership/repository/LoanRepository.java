package com.joyfe.dealership.repository;

import com.joyfe.dealership.model.Loan;

import java.util.List;

public interface LoanRepository extends Repository<Loan, Long> {

    Long nextId();

    List<Loan> findActiveByMember(String memberId);
}
