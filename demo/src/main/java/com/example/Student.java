package com.example;

import java.time.LocalDate;

public record Student(
        Long id,
        String name,
        String surname,
        Pohlavie sex,
        LocalDate birthDate
) {
    public enum Pohlavie {
        Man, Woman, Mutant
    }
}
