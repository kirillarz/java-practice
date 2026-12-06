package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Vector2D vector1 = new Vector2D(1, 2, 4, 6);
        Vector2D vector2 = new Vector2D(5, 1, 7, 4);

        Vector2D vector3 = vector1.add(vector2);
        System.out.println(vector3.getX());
        System.out.println(vector3.getY());

        System.out.println(vector1.dotProduct(vector2));

        System.out.println(vector1.multiply(2).getX());
        System.out.println(vector1.multiply(2).getY());

        System.out.println(vector1.length());
    }
}
