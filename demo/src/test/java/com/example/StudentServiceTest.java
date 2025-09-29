package com.example;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Set;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentServiceTest {

    @Test
    void testVypocitajPomer() {
        Student s1 = new Student(1L, "John", "Doe", Student.Pohlavie.Man, LocalDate.of(2005,5,20));
        Student s2 = new Student(2L, "Alice", "Smith", Student.Pohlavie.Woman, LocalDate.of(2006,3,15));
        Student s3 = new Student(3L, "Bob", "Brown", Student.Pohlavie.Man, LocalDate.of(2005,8,10));

        Set<Student> students = new HashSet<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);

        StudentService service = new StudentService(students);
        PomerGenderov result = service.vypocitajPomer();

        assertEquals(2, result.pocetChlapcov());
        assertEquals(1, result.pocetDievcat());

        // Optional: test ratios
        assertEquals(1.0 / 3.0, result.pomerDievcatKuChlapcam(), 0.0001);
        assertEquals(2.0 / 3.0, result.pomerChlapcovKDievcatam(), 0.0001);
    }
}