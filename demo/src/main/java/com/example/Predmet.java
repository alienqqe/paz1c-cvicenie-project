package com.example;

import java.util.Set;

public record Predmet(Long id, String name, int yearOfStudies, Set<Student> students) {
    
}
