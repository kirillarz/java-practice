package org.example;

public class Vector2D {
    private double x1;
    private double y1;
    private double x2;
    private double y2;


    public Vector2D (double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public double getX() {
        return this.x2 - this.x1;
    }

    public double getY() {
        return this.y2 - this.y1;
    }

    public Vector2D add(Vector2D vector2) {
        Vector2D resultVector = new Vector2D((this.x1), (this.y1), (this.x1+this.getX()+vector2.getX()), (this.y1+this.getY()+vector2.getY()));
        return resultVector;
    }

    public double dotProduct(Vector2D vector2) {
        return this.getX()*vector2.getX() + this.getY()*vector2.getY();
    }

    public Vector2D multiply(double k) {
        return new Vector2D(x1, y1, x1+(this.getX()*k), y1+(this.getY()*k));
    }

    public double length () {
        return Math.sqrt( Math.pow(this.getX(), 2) + Math.pow(this.getY(), 2)   );
    }

}