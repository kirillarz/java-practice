package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Practice2 {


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


    public static int[]  third_task (int N) {
        int len_N = 0;
        int N_copy = N;
        while (N_copy>0) {
            len_N++;
            N_copy = N_copy / 10;
        }

        int[] result = new int[len_N];

        int i = len_N-1;
        while (N > 0) {
            result[i] = (N % 10);
            N = N / 10;
            i--;
        }

        return result;
    }

    public static double fourth_task (double[] coordinates) {
        double x1 = coordinates[0];
        double y1 = coordinates[1];
        double x2 = coordinates[2];
        double y2 = coordinates[3];

        double perimeter = (x2-x1)*2 + (y1-y2)*2;
        return perimeter;
    }

    static double[] input_coordinates(Scanner scanner) {
        double[] coordinates = new double[4];

        System.out.println("Введите координаты прямоугольника: ");

        for (int i = 0; i<coordinates.length; i++) {
            coordinates[i] = scanner.nextDouble();
        }
        return coordinates;
    }

    static int input_int (Scanner scanner)  {
        System.out.print("Введи число: ");
        int data = scanner.nextInt();
        return data;
    }

    static void output (double result)  {
        System.out.print("Результат: ");
        System.out.println(result);
    }

    static void output(int[] result) {
        System.out.print("Результат: ");
        for (int i = result.length-1; i>=0; i--) {
            System.out.print(result[i]);
        }
        System.out.println();
    }

    static boolean check_int(int N) {
        return N>0;
    }

    static boolean check_coordinates(double[] coordinates) {
        return (coordinates[2] > coordinates[0]) && (coordinates[1] > coordinates[3]);
    }


    static void menu() {
        Scanner scanner = new Scanner(System.in);
        int input;
        double[] input_coor;
        while (true) {
            System.out.println("Что хочет пользователь на этот раз? \nВозможные варианты: \n1 - Первое задание \n2 - Задание 2 \n3 - Задание 3 \n4 - Задание 4 \n5 - Выйти\n");
            int ans = 0;

            try {
                ans = scanner.nextInt();

            switch (ans) {
                case 1:
                    input = input_int(scanner);
                    if (check_int(input)) {
                        output(first_task(input));
                    } else {
                        System.out.println("Чет у вас данные корявые");
                    }
                    break;
                case 2:
                    input = input_int(scanner);
                    if (check_int(input)) {
                        output(second_task(input));
                    } else {
                        System.out.println("Чет у вас данные корявые");
                    }
                    break;
                case 3:
                    input = input_int(scanner);
                    if (check_int(input)) {
                        output(third_task(input));
                    } else {
                        System.out.println("Чет у вас данные корявые");
                    }
                    break;
                case 4:
                    input_coor = input_coordinates(scanner);
                    if (check_coordinates(input_coor)) {
                        output(fourth_task(input_coor));
                    } else {
                        System.out.println("Чет у вас данные корявые");
                    }
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Не понял");
                    break;
            }


            } catch (InputMismatchException e) {
                System.out.println("Не понял");
                scanner.nextLine();
            }


        }
    }

}
