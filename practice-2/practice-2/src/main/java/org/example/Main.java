package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        menu();
    }


    static double first_task (int N) {
        double sum = 0;
        for (int i = 1; i<=N; i++) {
            sum = sum + (1.0/i);
        }
        return sum;
    }

    public static double second_task (int N) {
        double sum = 0;
        int flag = 1;
        for (int i = 1; i<=N; i++) {
            sum = sum + (1 + 0.1*i) * flag;
            flag = - flag;
        }
        return sum;
    }


    public static void  third_task (int N) {
        while (N > 0) {
            System.out.println(N % 10);
            N = N / 10;
        }
    }

    public static double fourth_task (double x1, double y1, double x2, double y2) {
        double perimeter = (x2-x1)*2 + (y1-y2)*2;
        return perimeter;
    }


    static void menu() {
        int N;
        while (true) {
            System.out.println("Что хочет пользователь на этот раз? \nВозможные варианты: \n1 - Первое задание \n2 - Задание 2 \n3 - Задание 3 \n4 - Задание 4 \n5 - Выйти\n");
            Scanner scanner = new Scanner(System.in);
            int ans = 0;

            try {
                ans = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Не понял");
            }

            switch (ans) {
                case 1:
                    System.out.println("введите число для первого задания:");
                    N = scanner.nextInt();
                    System.out.println(first_task(N));
                    break;
                case 2:
                    System.out.println("введите число для второго задания:");
                    N = scanner.nextInt();
                    System.out.println(second_task(N));
                    break;
                case 3:
                    System.out.println("введите число для третьего задания:");
                    N = scanner.nextInt();
                    third_task(N);
                    break;
                case 4:
                    System.out.println("Введите координаты прямоугольника для четвертого задания:");

                    System.out.println("x1:");
                    double x1 = scanner.nextDouble();

                    System.out.println("y1:");
                    double y1 = scanner.nextDouble();

                    System.out.println("x2:");
                    double x2 = scanner.nextDouble();

                    System.out.println("y2:");
                    double y2 = scanner.nextDouble();

                    System.out.println(fourth_task(x1, y1, x2, y2));
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Не понял");
                    break;
            }
        }
    }

}
