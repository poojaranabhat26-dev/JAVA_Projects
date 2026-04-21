class Car {
    String brand;
    int year;

    void displayDetails() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}

public class ClassObjectLab {
    public static void main(String[] args) {
        // Creating objects
        Car myCar = new Car();
        myCar.brand = "Tesla";
        myCar.year = 2023;
        
        myCar.displayDetails();
    }
}