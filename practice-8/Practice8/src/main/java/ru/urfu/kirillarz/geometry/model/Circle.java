package ru.urfu.kirillarz.geometry.model;

import java.util.Objects;

public class Circle extends Shape {
    private double radius;

    public Circle (String name, double radius) {
        if (radius<=0 || !Double.isFinite(radius)) {throw new IllegalArgumentException("Неправильные данные при создании фигуры");}

        super(name, ShapeType.CIRCLE);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double getPerimeter () {
        return 2* Math.PI * radius;
    }


    @Override
    public String toString () {
        return super.toString() + ", Радиус: "+ radius + ", Периметр: " + getPerimeter();
    }

    @Override
    public boolean equals(Object obj) {
        if (super.equals(obj) == false) {return false;}

        Circle other = (Circle) obj;

        return Double.compare(this.radius, other.radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radius);
    }
}
