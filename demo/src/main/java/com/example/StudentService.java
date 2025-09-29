package com.example;

import java.util.Set;

import static com.example.Student.Pohlavie.Man;
import static com.example.Student.Pohlavie.Woman;


public class StudentService {
    private Set<Student> students;

    public StudentService(Set<Student> students) {
        this.students = students;
    }

    public PomerGenderov vypocitajPomer(){
        int pocetChlapcov = 0;
        int pocetDievcat = 0;

        for(Student s: students){
            if (s.sex() == Man) pocetChlapcov++;
            else if (s.sex() == Woman) pocetDievcat++;
    }

        return new PomerGenderov(pocetChlapcov, pocetDievcat);
    }
    
}
