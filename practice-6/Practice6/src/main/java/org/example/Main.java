package org.example;

import org.example.geometry.*;

import java.util.Arrays;

public class Main {
    static void main() {

        // 1. Демонстрация enum
        System.out.println("1. Типы фигур:");

        for (ShapeType type : ShapeType.values()) {
            System.out.println(type);
        }


        // 2. Использование enum в switch
        System.out.println("\n2. Создание фигур через ShapeFactory:");

        Shape circle = ShapeFactory.createShape(
                ShapeType.CIRCLE, "Круг 1", 5);

        Shape rectangle = ShapeFactory.createShape(
                ShapeType.RECTANGLE, "Прямоугольник 1", 1, 2, 4, 6);

        System.out.println(circle);
        System.out.println(rectangle);


        // 3. Дополнительное поле в enum
        System.out.println("\n3. Названия типов фигур:");

        for (ShapeType type : ShapeType.values()) {
            System.out.println(type + " - " + type.getName());
        }


        // 4. record
        System.out.println("\n4. Работа с record Point:");

        Point p1 = new Point(3, 5);
        Point p2 = new Point(1, 2);
        Point p3 = new Point(3, 5);

        System.out.println(p1);
        System.out.println("X: " + p1.x());
        System.out.println("Y: " + p1.y());

        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p1.equals(p3): " + p1.equals(p3));

        System.out.println("HashCode p1: " + p1.hashCode());
        System.out.println("HashCode p3: " + p3.hashCode());


        // 5. Реализация Comparable в record
        System.out.println("\n5. Сравнение и сортировка точек:");

        System.out.println("p1.compareTo(p2): " + p1.compareTo(p2));
        System.out.println("p2.compareTo(p1): " + p2.compareTo(p1));
        System.out.println("p1.compareTo(p3): " + p1.compareTo(p3));

        Point[] points = {
                new Point(5, 2),
                new Point(1, 4),
                new Point(1, 2),
                new Point(3, 6)
        };

        System.out.println("До сортировки: " + Arrays.toString(points));

        Arrays.sort(points);

        System.out.println("После сортировки: " + Arrays.toString(points));


        // 6. Использование enum и record
        System.out.println("\n6. Работа с геометрическими фигурами:");

        Shape[] shapes = {
                circle,
                rectangle,
                ShapeFactory.createShape(ShapeType.CIRCLE, "Круг 2", 10),
                ShapeFactory.createShape(ShapeType.RECTANGLE,
                        "Прямоугольник 2", 2, 3, 8, 7)
        };

        double totalPerimeter = 0;

        for (Shape shape : shapes) {
            System.out.println(shape);
            totalPerimeter += shape.getPerimeter();
        }

        System.out.println("Общий периметр: " + totalPerimeter);

        Arrays.sort(shapes);

        System.out.println("\nФигуры после сортировки:");

        for (Shape shape : shapes) {
            System.out.println(shape);
        }

        System.out.println("\nОтсортированные вершины прямоугольника:");

        Rectangle rect = (Rectangle) rectangle;

        for (Point point : rect.getSortedPoints()) {
            System.out.println(point);
        }
    }
}