package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.LoanStatus;

import java.time.LocalDate;

public record LoanResponse(Long id, String isbn, String title, String memberId, String memberName,
                           LocalDate loanDate, LocalDate dueDate, LocalDate returnDate, LoanStatus status) {
}
