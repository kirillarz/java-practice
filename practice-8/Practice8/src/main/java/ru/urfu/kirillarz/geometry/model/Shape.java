package ru.urfu.kirillarz.geometry.model;

import java.util.Objects;

public abstract class Shape implements Comparable<Shape>{
    private String name;
    private final ShapeType type;

    public Shape (String name, ShapeType type) {
        if (name==null || name.isBlank()) {throw new IllegalArgumentException("Неправильные данные при создании фигуры");}

        this.name = name;
        this.type = type;
    }

    public ShapeType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public abstract double getPerimeter ();

    @Override
    public String toString() {
        return "Название: " + name +
                ", Тип: " + type.getName();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {return true;}

        if (obj == null) {return false;}

        if (this.getClass() != obj.getClass()) {return false;}

        Shape other = (Shape) obj;

        return Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public int compareTo(Shape other) {
        return Double.compare(this.getPerimeter(), other.getPerimeter());
    }
}
