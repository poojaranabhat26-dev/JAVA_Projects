abstract class Bank {
    // Abstract method (No body)
    abstract int getRateOfInterest();

    // Regular method
    void displayMsg() { System.out.println("Welcome to the Bank."); }
}

class SBI extends Bank {
    int getRateOfInterest() { return 7; }
}

class NIC extends Bank {
    int getRateOfInterest() { return 8; }
}

public class AbstractLab {
    public static void main(String[] args) {
        Bank b;
        b = new SBI();
        System.out.println("SBI Interest: " + b.getRateOfInterest() + "%");
        
        b = new NIC();
        System.out.println("NIC Interest: " + b.getRateOfInterest() + "%");
    }
}