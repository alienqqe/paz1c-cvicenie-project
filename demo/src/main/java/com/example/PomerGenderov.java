package com.example;

public record PomerGenderov(int pocetChlapcov, int pocetDievcat) {
    public int total() {
        return pocetChlapcov + pocetDievcat;
    }

    public double pomerDievcatKuChlapcam(){
        return (double) pocetDievcat / total();   // swapped
    }

    public double pomerChlapcovKDievcatam(){
        return (double) pocetChlapcov / total();  // swapped
    }
}
