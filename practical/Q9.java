// Base class
class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void start() {
        System.out.println(brand + " is starting at " + speed + " km/h.");
    }

    void stop() {
        System.out.println(brand + " is stopping.");
    }
}

// Subclass
class ElectricCar extends Vehicle {
    int batteryLevel;

    ElectricCar(String brand, int speed, int batteryLevel) {
        super(brand, speed); // Call base class constructor
        this.batteryLevel = batteryLevel;
    }

    // Override start method
    @Override
    void start() {
        super.start(); // Call base version
        System.out.println("Battery level: " + batteryLevel + "%");
    }

    // New method in subclass
    void charge() {
        System.out.println(brand + " is charging...");
    }
}

// Main class
public class Q9 {
// public class InheritanceFeaturesDemo {
    public static void main(String[] args) {
        ElectricCar tesla = new ElectricCar("Tesla", 120, 85);
        tesla.start();   // overridden method
        tesla.stop();    // inherited method
        tesla.charge();  // subclass method
    }
}
