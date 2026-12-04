package com.joyfe.dealership.dto;

// Petición de préstamo: qué libro y para qué socio.
public record LoanRequest(String isbn, String memberId) {
}
