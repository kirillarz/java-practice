package ru.urfu.kirillarz.geometry.service;
import ru.urfu.kirillarz.geometry.exception.ShapeNotFoundException;
import ru.urfu.kirillarz.geometry.exception.DuplicateShapeException;

import ru.urfu.kirillarz.geometry.model.Shape;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ShapeManager implements Iterable<Shape> {
    private final ArrayList<Shape> shapes = new ArrayList<>();

    public void addShape(Shape shape) {
        for (Shape other : shapes) {
            if (other.getName().equals(shape.getName())) {
                throw new DuplicateShapeException(
                        "Фигура с таким названием уже существует"
                );
            }
        }

        shapes.add(shape);
    }

    public void removeShape(int index) {
        shapes.remove(index);
    }

    public Shape getShape(int index) {
        return shapes.get(index);
    }

    public int getCount() {
        return shapes.size();
    }

    public double getTotalPerimeter() {
        double sum = 0;

        for (Shape shape : shapes) {
            sum += shape.getPerimeter();
        }

        return sum;
    }

    public Shape findShape(String name) throws ShapeNotFoundException {
        for (Shape shape : shapes) {
            if (shape.getName().equals(name)) {
                return shape;
            }
        }

        throw new ShapeNotFoundException(
                "Фигура с названием " + name + " не найдена"
        );
    }

    public Shape[] getShapes() {
        return shapes.toArray(new Shape[0]);
    }

    public void sortShapes() {
        Collections.sort(shapes);
    }

    @Override
    public Iterator<Shape> iterator() {
        return Collections.unmodifiableList(shapes).iterator();
    }
}
