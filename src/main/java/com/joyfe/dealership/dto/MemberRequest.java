package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.MembershipType;

// Alta de socio: el id no viene en la petición, lo asigna el servidor.
public record MemberRequest(String name, String email, MembershipType type) {
}
