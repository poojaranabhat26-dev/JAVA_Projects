class Printer {
    // Method Overloading (Same name, different parameters)
    void print(String text) { System.out.println("Printing text: " + text); }
    void print(int code) { System.out.println("Printing error code: " + code); }
}

class SmartPrinter extends Printer {
    // Method Overriding (Redefining base class method)
    @Override
    void print(String text) {
        System.out.println("Smart Print: " + text.toUpperCase());
    }
}

public class PolymorphismLab {
    public static void main(String[] args) {
        Printer p = new Printer();
        p.print(404); // Overloading

        Printer sp = new SmartPrinter(); // Upcasting
        sp.print("hello polymorphism"); // Overriding (Runtime Polymorphism)
    }
}