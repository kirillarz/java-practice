package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    void first_task() {
        int static_ = 8444;
        double credit = 1836.04441262834072765;
        byte z = 'Z';
        int three = '3';
        char i = 'I';
        char g = 'l';
        String array = "ласточка";
        char charU = 'U';
        double asdf = 1397.0734467333388714E-4;
        long l = 8610;
        double p = 5788.01442132212039299;
        int value = 6073;
        float str = 2288;
        byte i2 = 'a';
    }

    static void second_task() {
        Scanner in = new Scanner(System.in);
        double x = in.nextDouble();
        double y = 4 * Math.pow(x, 3) + 23 * x - 55;
        System.out.printf("%10.3f\n", y);
    }

    static void third_task() {
        Scanner in = new Scanner(System.in);
        double x = in.nextDouble();
        double y = in.nextDouble();
        if (x > y) {
            System.out.println(x);
        } else {
            System.out.println(y);
        }
    }

    static void fourth_task() {
        System.out.print("""
                Данная программа считает среднюю оценку по 3 предметам.
                Введите три оценки через пробел
                """);
        Scanner in = new Scanner(System.in);
        int mark1, mark2, mark3;
        try {
            mark1 = in.nextInt();
            mark2 = in.nextInt();
            mark3 = in.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Неверное число, принимаются только целые");
            return;
        }
        System.out.print("Ваша средняя оценка: ");
        System.out.printf("%5.2f\n", (double) (mark1 + mark2 + mark3) / 3);
    }

    static void menu() {
        while (true) {
            System.out.println("Что хочет пользователь на этот раз? \nВозможные варианты: \n1 - Инфа о разработчике \n2 - Задание 2 \n3 - Задание 3 \n4 - Задание 4 \n5 - Выйти\n") ;
            Scanner scanner = new Scanner(System.in);
            int ans = 0;

            try {
                ans = scanner.nextInt();
            } catch (InputMismatchException e)  {System.out.println("Не понял");}


            switch (ans) {
                case 1:
                    System.out.println("Вывод инфы о разрабе");
                    break;
                case 2:
                    System.out.println("Task 2");
                    second_task();
                    break;
                case 3:
                    System.out.println("Task 3");
                    third_task();
                    break;
                case 4:
                    System.out.println("Task 4");
                    fourth_task();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Не понял");
                    break;
            }

        }
    }


    static void main() {
        menu();
    }
}