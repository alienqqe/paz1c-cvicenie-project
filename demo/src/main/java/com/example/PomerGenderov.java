package com.example;

public record PomerGenderov(int pocetChlapcov, int pocetDievcat) {
    public int total() {
        return pocetChlapcov + pocetDievcat;
    }

    public double pomerDievcatKuChlapcam(){
        return (double) pocetChlapcov / (double) total() ;
    }

    public double pomerChlapcovKDievcatam(){
        return (double) pocetDievcat / (double) total() ;
    }
}
