package com.joyfe.dealership.service;

import com.joyfe.dealership.model.MembershipType;

// Cómo se calcula la multa por devolver tarde. Hay dos políticas.
public interface FinePolicy {

    int fineCents(MembershipType type, long daysLate);
}
