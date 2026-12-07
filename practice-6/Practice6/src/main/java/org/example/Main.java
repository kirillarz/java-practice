package org.example;

import org.example.geometry.Shape;
import org.example.geometry.Circle;
import org.example.geometry.Rectangle;
import java.util.Arrays;

public class Main {
    static void main() {
        Shape[] shapes = {
                new Circle("Круг 1", 5),
                new Rectangle("Прямоугольник 1", 1, 2, 4, 6),
                new Circle("Круг 2", 10),
                new Rectangle("Прямоугольник 2", 2, 3, 8, 7)
        };

        double totalPerimeter = 0;

        for (Shape shape : shapes) {
            System.out.println(shape);
            totalPerimeter += shape.getPerimeter();
        }

        System.out.println("Общий периметр: " + totalPerimeter);

        System.out.println(shapes[0].compareTo(shapes[1]));
        System.out.println(shapes[1].compareTo(shapes[0]));
        System.out.println(shapes[0].compareTo(shapes[0]));


        Arrays.sort(shapes);

        System.out.println("\nФигуры после сортировки:");

        for (Shape shape : shapes) {
            System.out.println(shape);
        }

    }
}