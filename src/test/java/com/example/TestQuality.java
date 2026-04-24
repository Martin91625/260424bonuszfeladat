package com.example;

import java.util.InputMismatchException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestQuality {
    
    @Test
    public void minosites_55_kozepes() {
        int pontszam = 55;

        String expected = "Közepes";
        String actual = Quality.minosites(pontszam);

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void minosites_30_elegseges() {
        int pontszam = 30;

        String expected = "Elégséges";
        String actual = Quality.minosites(pontszam);

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void minosites_2_elegtelen() {
        int pontszam = 2;

        String expected = "Elégtelen";
        String actual = Quality.minosites(pontszam);

        Assert.assertEquals(actual, expected);
    }


    @Test(expectedExceptions=InputMismatchException.class)
    public void minosites_neg10_error() {
        int pontszam = -10;
        Quality.minosites(pontszam);
    }
}
