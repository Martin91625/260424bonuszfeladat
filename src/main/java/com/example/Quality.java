package com.example;

public class Quality {

    public static String minosites(int pontszam) {
        if (pontszam > 80) {
        return "Jeles";
        } else if (pontszam > 60) {
        return "Jó";
        } else {
        return "Megfelelt";
        }
    }
}