package ru.urfu.kirillarz.geometry.model;

public record Point(double x, double y)
        implements Comparable<Point> {

    @Override
    public int compareTo(Point other) {
        int result = Double.compare(this.x, other.x);

        if (result != 0) {
            return result;
        }

        return Double.compare(this.y, other.y);
    }
}