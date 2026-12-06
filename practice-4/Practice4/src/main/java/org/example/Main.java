package org.example;

import java.time.LocalDate;

import org.example.geometry.Rectangle;
import org.example.geometry.Circle;
import org.example.geometry.Shape;

public class Main {
    static void main() {

        // Задание 1
        System.out.println("Задание 1");

        Vector2D vector1 = new Vector2D(1, 2, 4, 6);
        Vector2D vector2 = new Vector2D(5, 1, 7, 4);

        Vector2D vector3 = vector1.add(vector2);
        System.out.println(vector3.getX());
        System.out.println(vector3.getY());

        System.out.println(vector1.dotProduct(vector2));

        Vector2D vector4 = vector1.multiply(2);
        System.out.println(vector4.getX());
        System.out.println(vector4.getY());

        System.out.println(vector1.length());


        // Задание 2
        System.out.println("\nЗадание 2");

        TextDocument textDocument = new TextDocument(
                "Отчёт по практике", "Кирилл",
                LocalDate.of(2026, 12, 6), 15, 3500);

        SpreadsheetDocument spreadsheetDocument = new SpreadsheetDocument(
                "Финансовый отчёт", "Олег",
                LocalDate.of(2026, 12, 3), 5, 1200);

        PresentationDocument presentationDocument = new PresentationDocument(
                "Защита проекта", "Динар",
                LocalDate.of(2026, 12, 1), 12);

        TextDocument textDocument2 = new TextDocument(
                "Отчёт по практике", "Кирилл",
                LocalDate.of(2026, 12, 6), 15, 3500);

        System.out.println(textDocument == textDocument2);
        System.out.println(textDocument.equals(textDocument2));
        System.out.println(textDocument.equals(spreadsheetDocument));
        System.out.println(textDocument.equals(null));
        System.out.println(textDocument.hashCode() == textDocument2.hashCode());


        // Задание 4
        System.out.println("\nЗадание 4");

        SpreadsheetDocument spreadsheetDocument2 = new SpreadsheetDocument(
                "Расходы", "Тимофей",
                LocalDate.of(2026, 12, 4), 3, 800);

        PresentationDocument presentationDocument2 = new PresentationDocument(
                "Доклад", "Ярослав",
                LocalDate.of(2026, 12, 5), 8);

        Document[] documents = {
                textDocument, textDocument2,
                spreadsheetDocument, spreadsheetDocument2,
                presentationDocument, presentationDocument2
        };

        int totalSize = 0;

        for (Document document : documents) {
            System.out.println(document.toString());
            totalSize += document.getSize();
        }

        System.out.println("Общий размер: " + totalSize + " байт");


        System.out.println("\nЗадание 3");

        Rectangle rectangle = new Rectangle("Прямоугольник", 1, 2, 4, 6);
        Circle circle = new Circle("Круг", 5);

        Shape rectangle2 = new Rectangle("Прямоугольник 2", 2, 3, 8, 7);
        Shape circle2 = new Circle("Круг 2", 10);

        Shape[] shapes = {rectangle, rectangle2, circle, circle2};

        double totalPerimeter = 0;

        for (Shape shape : shapes) {
            System.out.println(shape);
            totalPerimeter += shape.getPerimeter();
        }

        System.out.println("Общий периметр: " + totalPerimeter);

        try {
            Circle circle3 = new Circle("Круг 3", -5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        Rectangle rectangle3 = new Rectangle("Прямоугольник", 1, 2, 4, 6);

        System.out.println(rectangle.equals(rectangle3));
        System.out.println(rectangle.equals(circle));
        System.out.println(rectangle.hashCode() == rectangle3.hashCode());

    }
}