package ru.urfu.kirillarz.geometry.service;

import ru.urfu.kirillarz.geometry.model.Circle;
import ru.urfu.kirillarz.geometry.model.Rectangle;
import ru.urfu.kirillarz.geometry.model.Shape;
import ru.urfu.kirillarz.geometry.model.ShapeType;

public class ShapeFactory {

    public static Shape createShape(ShapeType type,
                                    String name,
                                    double... params) {
        switch (type) {
            case CIRCLE:
                if (params.length != 1) {
                    throw new IllegalArgumentException("Нужен радиус");
                }
                return new Circle(name, params[0]);

            case RECTANGLE:
                if (params.length != 4) {
                    throw new IllegalArgumentException("Нужны 4 координаты");
                }
                return new Rectangle(name, params[0], params[1],
                        params[2], params[3]);

            default:
                throw new IllegalArgumentException("Неизвестный тип фигуры");
        }
    }
}