package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

class VacationServiceTest {

    @Test
    public void basicCaseExample1() {
        VacationService service = new VacationService();

        int vacationMonths = service.calculate(10000, 3000, 20000);

        System.out.println("Придется поработать, количество месяцев отдыха: " + vacationMonths);

        Assertions.assertEquals(3, vacationMonths);
    }


    @Test
    public void basicCaseExample2() {
        VacationService service = new VacationService();

        int vacationMonths = service.calculate(100000, 60000, 150000);

        System.out.println("Придется поработать, количество месяцев отдыха: " + vacationMonths);

        Assertions.assertEquals(2, vacationMonths);
    }

    @Test
    public void chillCase() {
        VacationService service = new VacationService();

        int vacationMonths = service.calculate(10000, 3000, 0);

        System.out.println("Отдыхаем каждый месяц: месяцев отдыха: " + vacationMonths);

        Assertions.assertEquals(8, vacationMonths);
    }

    @Test
    public void neverChillCase() {
        VacationService service = new VacationService();

        int vacationMonths = service.calculate(10000, 3000, 1000000);

        System.out.println("Никогда не отдыхаем: месяцев отдыха = " + vacationMonths);

        Assertions.assertEquals(0, vacationMonths);
    }

    @Test
    public void incomeEqualsСonsumption() {
        VacationService service = new VacationService();

        int vacationMonths = service.calculate(5000, 5000, 10000);

        System.out.println("Никогда не отдыхаем: месяцев отдыха = " + vacationMonths);

        Assertions.assertEquals(0, vacationMonths);
    }


        @ParameterizedTest
        @CsvFileSource(resources = "/vacation.csv")
        public void vacationTimeParametrize(int expected, int income, int expenses, int threshold) {
            VacationService service = new VacationService();
            int actual = service.calculate(income, expenses, threshold);
            assertEquals(expected, actual); // Используем статический импорт для упрощения записи
        }
    }
