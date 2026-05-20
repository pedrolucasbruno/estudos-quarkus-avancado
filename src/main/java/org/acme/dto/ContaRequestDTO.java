package org.acme.dto;

public record ContaRequestDTO(String email) {
    @Override
    public String toString() {
        return email;
    }
}
