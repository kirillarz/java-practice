package org.example;

import org.example.geometry.*;
import java.util.Scanner;

public class Menu {
    private final Scanner in = new Scanner(System.in);
    private final ShapeManager manager = new ShapeManager();

    public void run() {
        while (true) {
            System.out.println("\n=== Geometry Manager ===");
            System.out.println("1. Добавить фигуру");
            System.out.println("2. Показать все фигуры");
            System.out.println("3. Удалить фигуру");
            System.out.println("4. Найти фигуру");
            System.out.println("5. Рассчитать общий периметр");
            System.out.println("0. Выход");

            System.out.print("Выберите действие: ");

            switch (in.nextLine()) {
                case "1" -> addShape();
                case "2" -> showShapes();
                case "3" -> removeShape();
                case "4" -> findShape();
                case "5" -> System.out.println(
                        "Общий периметр: " + manager.getTotalPerimeter());
                case "0" -> {
                    return;
                }
                default -> System.out.println("Неверная команда");
            }
        }
    }

    private void addShape() {
        System.out.println("1. Круг");
        System.out.println("2. Прямоугольник");
        System.out.print("Выберите тип фигуры: ");

        String type = in.nextLine();

        if (!type.equals("1") && !type.equals("2")) {
            System.out.println("Неизвестный тип фигуры");
            return;
        }

        System.out.print("Введите название: ");
        String name = in.nextLine();

        try {
            switch (type) {
                case "1" -> {
                    System.out.print("Введите радиус: ");
                    double radius = Double.parseDouble(in.nextLine());

                    manager.addShape(new Circle(name, radius));
                }

                case "2" -> {
                    System.out.print("Введите x1: ");
                    double x1 = Double.parseDouble(in.nextLine());

                    System.out.print("Введите y1: ");
                    double y1 = Double.parseDouble(in.nextLine());

                    System.out.print("Введите x2: ");
                    double x2 = Double.parseDouble(in.nextLine());

                    System.out.print("Введите y2: ");
                    double y2 = Double.parseDouble(in.nextLine());

                    manager.addShape(new Rectangle(name, x1, y1, x2, y2));
                }
            }

            System.out.println("Фигура успешно добавлена");

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showShapes() {
        if (manager.getCount() == 0) {
            System.out.println("Список фигур пуст");
            return;
        }

        Shape[] shapes = manager.getShapes();

        for (int i = 0; i < shapes.length; i++) {
            System.out.println((i + 1) + ". " + shapes[i]);
        }
    }

    private void removeShape() {
        if (manager.getCount() == 0) {
            System.out.println("Список фигур пуст");
            return;
        }

        showShapes();

        System.out.print("Введите номер фигуры: ");

        try {
            int index = Integer.parseInt(in.nextLine()) - 1;

            manager.removeShape(index);

            System.out.println("Фигура успешно удалена");

        } catch (NumberFormatException e) {
            System.out.println("Необходимо ввести число");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Фигуры с таким номером нет");
        }
    }

    private void findShape() {
        System.out.print("Введите название фигуры: ");
        String name = in.nextLine();

        Shape shape = manager.findShape(name);

        if (shape == null) {
            System.out.println("Фигура не найдена");
        } else {
            System.out.println(shape);
        }
    }
}