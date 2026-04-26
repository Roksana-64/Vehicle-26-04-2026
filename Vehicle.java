
class Vehicle {
    private String brand;
    private String color;

    public Vehicle(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    public void start() {
        System.out.println("Vehicle Brand: " + this.brand);
        System.out.println("Vehicle Color: " + this.color);
        System.out.println("Vehicle is starting...");
        System.out.println();
    }
}

public class MainVehicle {
    public static void main(String[] args) {
        // Checking if arguments exist and are provided in pairs
        if (args.length == 0 || args.length % 2 != 0) {
            System.out.println("Please provide brand and color in pairs via command line arguments.");
            return;
        }

        // Loop through the arguments, jumping by 2 to get (brand, color) pairs
        for (int i = 0; i < args.length; i += 2) {
            String brand = args[i];
            String color = args[i + 1];

            // Create object and call start method
            Vehicle v = new Vehicle(brand, color);
            v.start();
        }
    }
}