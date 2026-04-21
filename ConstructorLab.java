class Laptop {
    String model;

    // Parameterized Constructor
    Laptop(String m) {
        model = m;
        System.out.println("Laptop object created.");
    }

    void show() {
        System.out.println("Model: " + model);
    }
}

public class ConstructorLab {
    public static void main(String[] args) {
        Laptop lap = new Laptop("MacBook Pro");
        lap.show();
    }
}