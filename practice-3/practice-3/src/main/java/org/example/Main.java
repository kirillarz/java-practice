package org.example;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        first_task(array);

        secondTask(array);

        double[] thirdArray = {1., 2.5, 3., 3.5, 4.};
        double[] B = thirdTask(thirdArray);
        for (int i = 0; i < B.length; i++) {
            System.out.print(B[i] + ", ");
        }
        System.out.println();


        int[][] matrix = {{11, 12, 13}, {21, 22, 23}, {31, 32, 33}};
        int[] output = fourthTask(matrix);
        for (int i = 0; i < output.length; i++) {
            System.out.print(output[i] + ", ");
        }



        Practice2.menu();

    }


    public static void first_task(int[] array) {
        int[] odd = new int[(array.length + 1) / 2];
        int[] even = new int[array.length / 2];

        int i_even = 0;
        int i_odd = 0;

        for (int i = 0; i < array.length; i += 2) {
            odd[i_odd] = array[i];
            i_odd++;
        }
        for (int i = 1; i < array.length; i += 2) {
            even[i_even] = array[i];
            i_even++;
        }

        Arrays.sort(even);
        Arrays.sort(odd);

        for (int i = 0; i < odd.length; i++) {
            System.out.print(odd[i] + ", ");
        }

        System.out.println();

        for (int i = even.length - 1; i >= 0; i--) {
            System.out.print(even[i] + ", ");
        }

        System.out.println();

    }

    public static void secondTask(int[] array) {
        boolean prevIsEven = true;
        boolean currentIsEven;
        for (int i = 0; i < array.length; i++) {
            if (i == 0) {
                prevIsEven = array[i] % 2 == 0;
                continue;
            } else {

                currentIsEven = array[i] % 2 == 0;
                if (prevIsEven == currentIsEven) {
                    System.out.println(i + 1);
                    return;
                }
                prevIsEven = currentIsEven;

            }

        }
        System.out.println("0");

    }


    public static double[] thirdTask(double[] A) {
        double[] B = new double[A.length];
        double prevSum = 0.;

        for (int i = A.length - 1; i >= 0; i--) {
            B[i] = (prevSum + A[i]) / (A.length - i);
            prevSum += A[i];
        }

        return B;
    }


    public static int[] fourthTask(int[][] array) {
        int center = array.length / 2;

        int top = 0;
        int bottom = array.length;
        int left = 0;
        int right = array.length;

        int[] output = new int[array.length * array.length];
        int iOutput = 0;

        while (iOutput < array.length * array.length) {
            // идем по левой стенке
            for (int i = top; i < bottom; i++) {
                output[iOutput] = array[i][left];
                iOutput++;
            }
            left++;

            // идем по нижней стороне
            for (int i = left; i < right; i++) {
                output[iOutput] = array[bottom - 1][i];
                iOutput++;
            }
            bottom--;

            // идем по правой стенке
            for (int i = bottom - 1; i >= top; i--) {
                output[iOutput] = array[i][right - 1];
                iOutput++;
            }
            right--;


            // идем по верхней стороне
            for (int i = right - 1; i >= left; i--) {
                output[iOutput] = array[top][i];
                iOutput++;
            }
            top++;


        }
        return output;


    }


}
