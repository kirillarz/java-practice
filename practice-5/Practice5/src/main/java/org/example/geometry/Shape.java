package org.example.geometry;
import java.util.Objects;

public abstract class Shape implements Comparable<Shape>{
    private String name;

    public Shape (String name) {
        if (name==null || name.isBlank()) {throw new IllegalArgumentException("Неправильные данные при создании фигуры");}

        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getPerimeter ();

    @Override
    public String toString () {
        return "Название: " + name;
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
