package ru.urfu.kirillarz.geometry.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import ru.urfu.kirillarz.geometry.model.*;
import ru.urfu.kirillarz.geometry.service.ShapeFactory;

import java.io.File;
import java.io.IOException;

public class ShapeStorage {
    private final ObjectMapper mapper = new ObjectMapper();
    private final File file = new File("shapes.json");

    private ShapeData toData(Shape shape) {
        switch (shape.getType()) {
            case CIRCLE -> {
                Circle circle = (Circle) shape;

                return new ShapeData(
                        circle.getType(),
                        circle.getName(),
                        new double[]{circle.getRadius()}
                );
            }

            case RECTANGLE -> {
                Rectangle rectangle = (Rectangle) shape;

                return new ShapeData(
                        rectangle.getType(),
                        rectangle.getName(),
                        new double[]{
                                rectangle.getPoint1().x(),
                                rectangle.getPoint1().y(),
                                rectangle.getPoint2().x(),
                                rectangle.getPoint2().y()
                        }
                );
            }

            default -> throw new IllegalArgumentException(
                    "Неизвестный тип фигуры"
            );
        }
    }

    private Shape fromData(ShapeData data) {
        return ShapeFactory.createShape(
                data.type(),
                data.name(),
                data.params()
        );
    }

    public void save(Shape[] shapes) throws IOException {
        ShapeData[] data = new ShapeData[shapes.length];

        for (int i = 0; i < shapes.length; i++) {
            data[i] = toData(shapes[i]);
        }

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(file, data);
    }

    public Shape[] load() throws IOException {
        if (!file.exists()) {
            return new Shape[0];
        }

        ShapeData[] data = mapper.readValue(
                file,
                ShapeData[].class
        );

        if (data == null) {
            throw new IOException("Некорректное содержимое файла");
        }

        Shape[] shapes = new Shape[data.length];

        for (int i = 0; i < data.length; i++) {
            shapes[i] = fromData(data[i]);
        }

        return shapes;
    }
}