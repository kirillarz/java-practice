package org.example.geometry;
import java.util.Objects;

public class Rectangle extends Shape {
    private double x1;
    private double y1;
    private double x2;
    private double y2;

    public Rectangle (String name, double x1, double y1, double x2, double y2) {
        if (!Double.isFinite(x1) || !Double.isFinite(y1) ||
                !Double.isFinite(x2) || !Double.isFinite(y2) || x1==x2 || y1==y2) {throw new IllegalArgumentException("Неправильные данные при создании фигуры");}

        super(name);
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    @Override
    public double getPerimeter () {
        return 2 * (Math.abs(x2-x1) + Math.abs(y2-y1));
    }

    @Override
    public String toString () {
        return super.toString() + ", Координаты: ("+ x1 + ", "+ y1 + "), ("+ x2 + ", "+ y2 + "), Периметр: " + getPerimeter();
    }

    @Override
    public boolean equals(Object obj) {
        if (super.equals(obj) == false) {return false;}

        Rectangle other = (Rectangle) obj;

        return Double.compare(this.x1, other.x1) == 0 &&
                Double.compare(this.y1, other.y1) == 0 &&
                Double.compare(this.x2, other.x2) == 0 &&
                Double.compare(this.y2, other.y2) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), x1, y1, x2, y2);
    }
}
