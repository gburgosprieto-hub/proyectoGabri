package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.LoanStatus;

// Cuerpo del PATCH: {"status": "RETURNED"} (diseño de 03.02)
public record LoanStatusChange(LoanStatus status) {
}
