// Define the class
class Car {
    // Fields (Properties)
    String brand;
    String model;
    int year;

    // Method (Behavior)
    void displayDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Model: " + model);
        System.out.println("Car Year: " + year);
    }
}

public class Test {
    public static void main(String[] args) {
        // Create an object of the Car class
        Car myCar = new Car();

        // Assign values to the object's properties
        myCar.brand = "Toyota";
        myCar.model = "Corolla";
        myCar.year = 2020;

        // Call the object's method to display details
        myCar.displayDetails();
    }
}
