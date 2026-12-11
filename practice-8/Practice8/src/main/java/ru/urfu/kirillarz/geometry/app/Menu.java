package ru.urfu.kirillarz.geometry.app;

import ru.urfu.kirillarz.geometry.exception.ShapeNotFoundException;
import ru.urfu.kirillarz.geometry.exception.DuplicateShapeException;
import ru.urfu.kirillarz.geometry.model.Point;
import ru.urfu.kirillarz.geometry.model.Rectangle;
import ru.urfu.kirillarz.geometry.model.Shape;
import ru.urfu.kirillarz.geometry.model.ShapeType;
import ru.urfu.kirillarz.geometry.service.ShapeFactory;
import ru.urfu.kirillarz.geometry.service.ShapeManager;
import ru.urfu.kirillarz.geometry.storage.ShapeStorage;
import java.io.IOException;

import java.util.Scanner;

public class Menu {
    private final Scanner in = new Scanner(System.in);
    private final ShapeManager manager = new ShapeManager();
    private final ShapeStorage storage = new ShapeStorage();

    public void run() {
        if (!loadShapes()) {
            return;
        }

        while (true) {
            System.out.println("\n=== Geometry Manager ===");
            System.out.println("1. Добавить фигуру");
            System.out.println("2. Показать все фигуры");
            System.out.println("3. Удалить фигуру");
            System.out.println("4. Найти фигуру");
            System.out.println("5. Рассчитать общий периметр");
            System.out.println("6. Отсортировать фигуры");
            System.out.println("7. Сравнить две фигуры");
            System.out.println("8. Показать отсортированные вершины прямоугольника");
            System.out.println("0. Выход");

            System.out.print("Выберите действие: ");

            switch (in.nextLine()) {
                case "1" -> addShape();
                case "2" -> showShapes();
                case "3" -> removeShape();
                case "4" -> findShape();
                case "5" -> System.out.println(
                        "Общий периметр: " + manager.getTotalPerimeter());
                case "6" -> sortShapes();
                case "7" -> compareShapes();
                case "8" -> showRectanglePoints();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Неверная команда");
            }
        }
    }

    private boolean loadShapes() {
        try {
            Shape[] shapes = storage.load();

            for (Shape shape : shapes) {
                manager.addShape(shape);
            }

            System.out.println("Загружено фигур: " + manager.getCount());
            return true;

        } catch (IOException | RuntimeException e) {
            System.out.println("Ошибка загрузки: " + e.getMessage());
            return false;
        }
    }

    private void saveShapes() {
        try {
            storage.save(manager.getShapes());
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private void addShape() {
        ShapeType[] types = ShapeType.values();

        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getName());
        }

        System.out.print("Выберите тип фигуры: ");

        ShapeType type;

        try {
            int index = Integer.parseInt(in.nextLine()) - 1;
            type = types[index];
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Неизвестный тип фигуры");
            return;
        }

        System.out.print("Введите название: ");
        String name = in.nextLine();

        try {
            switch (type) {
                case CIRCLE -> {
                    System.out.print("Введите радиус: ");
                    double radius = Double.parseDouble(in.nextLine());

                    manager.addShape(ShapeFactory.createShape(type, name, radius));
                }

                case RECTANGLE -> {
                    System.out.print("Введите x1: ");
                    double x1 = Double.parseDouble(in.nextLine());

                    System.out.print("Введите y1: ");
                    double y1 = Double.parseDouble(in.nextLine());

                    System.out.print("Введите x2: ");
                    double x2 = Double.parseDouble(in.nextLine());

                    System.out.print("Введите y2: ");
                    double y2 = Double.parseDouble(in.nextLine());

                    manager.addShape(ShapeFactory.createShape(type, name, x1, y1, x2, y2));
                }
            }

            System.out.println("Фигура успешно добавлена");
            saveShapes();

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }   catch (DuplicateShapeException e) {
        System.out.println("Ошибка: " + e.getMessage());
    }
    }

    private void showShapes() {
        if (manager.getCount() == 0) {
            System.out.println("Список фигур пуст");
            return;
        }

        int i = 1;

        for (Shape shape : manager) {
            System.out.println(i + ". " + shape);
            i++;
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
            saveShapes();

        } catch (NumberFormatException e) {
            System.out.println("Необходимо ввести число");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Фигуры с таким номером нет");
        }
    }

    private void findShape() {
        System.out.print("Введите название фигуры: ");
        String name = in.nextLine();

        try {
            Shape shape = manager.findShape(name);
            System.out.println(shape);

        } catch (ShapeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void sortShapes() {
        manager.sortShapes();
        saveShapes();
        System.out.println("Фигуры отсортированы по периметру");
        showShapes();
    }

    private void compareShapes() {
        if (manager.getCount() < 2) {
            System.out.println("Необходимо добавить хотя бы две фигуры");
            return;
        }

        showShapes();

        try {
            System.out.print("Введите номер первой фигуры: ");
            Shape first = manager.getShape(Integer.parseInt(in.nextLine()) - 1);

            System.out.print("Введите номер второй фигуры: ");
            Shape second = manager.getShape(Integer.parseInt(in.nextLine()) - 1);

            int result = first.compareTo(second);

            if (result < 0) {
                System.out.println("Периметр первой фигуры меньше");
            } else if (result > 0) {
                System.out.println("Периметр первой фигуры больше");
            } else {
                System.out.println("Периметры фигур равны");
            }

            System.out.println("Фигуры равны по equals: " + first.equals(second));

        } catch (NumberFormatException e) {
            System.out.println("Необходимо ввести число");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Фигуры с таким номером нет");
        }
    }

    private void showRectanglePoints() {
        if (manager.getCount() == 0) {
            System.out.println("Список фигур пуст");
            return;
        }

        showShapes();
        System.out.print("Введите номер прямоугольника: ");

        try {
            Shape shape = manager.getShape(Integer.parseInt(in.nextLine()) - 1);

            if (shape.getType() != ShapeType.RECTANGLE) {
                System.out.println("Выбранная фигура не является прямоугольником");
                return;
            }

            Rectangle rectangle = (Rectangle) shape;

            System.out.println("Отсортированные вершины:");

            for (Point point : rectangle.getSortedPoints()) {
                System.out.println("(" + point.x() + ", " + point.y() + ")");
            }

        } catch (NumberFormatException e) {
            System.out.println("Необходимо ввести число");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Фигуры с таким номером нет");
        }
    }
}
