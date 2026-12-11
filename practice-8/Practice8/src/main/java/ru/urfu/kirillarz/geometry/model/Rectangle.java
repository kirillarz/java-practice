package ru.urfu.kirillarz.geometry.model;

import java.util.Objects;
import java.util.Arrays;

public class Rectangle extends Shape {
    private final Point point1;
    private final Point point2;

    public Rectangle (String name, double x1, double y1, double x2, double y2) {
        if (!Double.isFinite(x1) || !Double.isFinite(y1) ||
                !Double.isFinite(x2) || !Double.isFinite(y2) || x1==x2 || y1==y2) {throw new IllegalArgumentException("Неправильные данные при создании фигуры");}

        super(name, ShapeType.RECTANGLE);
        this.point1 = new Point(x1, y1);
        this.point2 = new Point(x2, y2);
    }

    public Point getPoint1() {
        return point1;
    }

    public Point getPoint2() {
        return point2;
    }

    @Override
    public double getPerimeter() {
        return 2 * (Math.abs(point2.x() - point1.x()) + Math.abs(point2.y() - point1.y()));
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Координаты: " + point1 + ", " + point2 +
                ", Периметр: " + getPerimeter();
    }

    @Override
    public boolean equals(Object obj) {
        if (super.equals(obj) == false) {
            return false;
        }

        Rectangle other = (Rectangle) obj;

        return this.point1.equals(other.point1) &&
                this.point2.equals(other.point2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), point1, point2);
    }

    public Point[] getSortedPoints() {
        Point[] points = {
                point1,
                new Point(point1.x(), point2.y()),
                new Point(point2.x(), point1.y()),
                point2
        };

        Arrays.sort(points);

        return points;
    }
}
