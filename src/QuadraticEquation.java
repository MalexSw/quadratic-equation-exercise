package com.epam.rd.autotasks;

import static java.lang.Math.sqrt;
import java.util.Locale;
import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();
        int d = (int) (b * b - 4 * a * c);
        if (d < 0) {
            System.out.println("no roots");
        } else if (d == 0) {
            System.out.printf("%.5f", -b / (2 * a));
        } else {
            System.out.printf("%.5f %.5f", (-b - sqrt(d)) / (2 * a), (-b + sqrt(d)) / (2 * a));
        }


    }

}