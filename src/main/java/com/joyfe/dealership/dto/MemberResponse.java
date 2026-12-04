package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.MembershipType;

public record MemberResponse(String id, String name, String email, MembershipType type) {
}
