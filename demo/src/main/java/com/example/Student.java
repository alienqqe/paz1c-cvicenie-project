package com.example;

public record Student(Long id;
    String name;
    String surname;
    Gender sex;
    LocalDate birthDate;
) {
    public enum Pohlavie{
        Man, Woman, Mutant
    }
}
