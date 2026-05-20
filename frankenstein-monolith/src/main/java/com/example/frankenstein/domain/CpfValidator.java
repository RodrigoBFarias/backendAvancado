package com.example.frankenstein.domain;

import org.springframework.stereotype.Component;

@Component
public class CpfValidator {

    public void validate(String cpf) {
        if (cpf == null || !cpf.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF invalido");
        }
    }
}
