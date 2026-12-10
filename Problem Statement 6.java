Problem Statement 6:
6. Vehicle Management System: Design a Java application to manage different types of vehicles. Create a base class Vehicle with subclasses Car, Bike, and Truck. Demonstrate method overriding for displaying vehicle details. Use packages to organize the classes. Implement dynamic method dispatch while processing vehicles. (Use concept of Inheritance, Method overriding , Dynamic method dispatch and Abstract class and packages).

Code :
Vehicle.java 
package vehicles;

public abstract class Vehicle {
    protected String brand;
    protected String model;

    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public abstract void displayDetails();
}
Car.java:
package vehicles;

public class Car extends Vehicle {
    private int numDoors;

    public Car(String brand, String model, int numDoors) {
        super(brand, model);
        this.numDoors = numDoors;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car: " + brand + " " + model + " | Doors: " + numDoors);
    }
}
Bike.java :
package vehicles;

public class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, String model, boolean hasGear) {
        super(brand, model);
        this.hasGear = hasGear;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike: " + brand + " " + model + " | Geared: " + hasGear);
    }
} 
Truck.java:
package vehicles;

public class Truck extends Vehicle {
    private double payloadCapacity;

    public Truck(String brand, String model, double payloadCapacity) {
        super(brand, model);
        this.payloadCapacity = payloadCapacity;
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck: " + brand + " " + model + " | Payload Capacity: " + payloadCapacity + " tons");
    }
}
