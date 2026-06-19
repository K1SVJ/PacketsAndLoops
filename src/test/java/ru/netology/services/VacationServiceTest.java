package ru.netology.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class VacationServiceTest {
    @Test
    void shouldReturn3MonthsForFirstExample() {

        VacationService service = new VacationService();


        int income = 10000;
        int expenses = 3000;
        int threshold = 20000;
        int expected = 3; //


        int actual = service.calculate(income, expenses, threshold);


        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldReturn2MonthsForSecondExample() {
        VacationService service = new VacationService();

        int income = 100000;
        int expenses = 60000;
        int threshold = 150000;
        int expected = 2;

        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldReturn0MonthsWhenThresholdTooHigh() {
        VacationService service = new VacationService();

        int income = 1000;
        int expenses = 900;
        int threshold = 10000;
        int expected = 0;

        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldReturn10MonthsWhenThresholdIsZero() {
        VacationService service = new VacationService();

        int income = 10000;
        int expenses = 100;
        int threshold = 0;
        int expected = 10;

        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);
    }

}
