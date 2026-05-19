package ru.gb.novoseltsev.DataAndFunctions;

import java.math.BigDecimal;
import java.util.Scanner;

public class BigArithmetics {
    public static void main(String[] args) {
        BigDecimal a = BigDecimal.valueOf(1000000);

        Scanner scanner = new Scanner(System.in);
        BigDecimal b = scanner.nextBigDecimal();

        System.out.println(b.multiply(a));



    }
}
