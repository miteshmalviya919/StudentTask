
package obprogramming;

// Parent class (Super Class)
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

// Child class (Sub Class)
class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving...");
    }
}

// Another Child class
class Bike extends Vehicle {
    void ride() {
        System.out.println("Bike is riding...");
    }
}

// Main class to test
class InheritanceDemo {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();  // inherited from Vehicle
        car.drive();  // defined in Car

        Bike bike = new Bike();
        bike.start(); // inherited from Vehicle
        bike.ride();  // defined in Bike
    }
}