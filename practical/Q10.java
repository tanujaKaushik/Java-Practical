class Device {
    public void start() {
        System.out.println("Device is starting..."); // instance method
    }

    public static void info() {
        System.out.println("General device info."); // static method
    }
}

class Laptop extends Device {
    @Override
    public void start() {
        System.out.println("Laptop is booting up..."); // overrides Device.start()
    }

    public static void info() {
        System.out.println("Laptop-specific info."); // hides Device.info()
    }
}

public class Q10{
// public class MethodOverrideHideDemo {
    public static void main(String[] args) {
        Device d = new Laptop(); // reference of parent, object of child

        d.start(); // calls Laptop.start() → overridden method
        d.info();  // calls Device.info() → hidden method (based on reference type)

        System.out.println("\nDirect call using Laptop reference:");
        Laptop l = new Laptop();
        l.start(); // calls Laptop.start()
        l.info();  // calls Laptop.info()
    }
}
