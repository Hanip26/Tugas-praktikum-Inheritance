/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan7;

/**
 *
 * @author msi
 */
// Latihan3Shape.java
abstract class Shape {
    abstract double area();
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

class Rectangle extends Shape {
    double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

public class Latihan3Shape {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Triangle(5, 10),
            new Rectangle(4, 6),
            new Circle(10)
        };

        double totalArea = 0;
        for (Shape s : shapes) {
            double a = s.area();
            System.out.println(s.getClass().getSimpleName() + " area: " + a);
            totalArea += a;
        }

        System.out.println("Total area: " + totalArea);
    }
}
