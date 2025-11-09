/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan7;

/**
 *
 * @author msi
 */
class Vehicle {
    String brand;

    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts");
    }
}

class Motorcycle extends Vehicle {
    @Override
    void start() {
        System.out.println("Motorcycle starts");
    }
}

public class Latihan1Kendaraan {
    public static void main(String[] args) {
        Vehicle[] vehicles = { new Car(), new Motorcycle() };

        for (Vehicle v : vehicles) {
            v.start();
        }
    }
}
