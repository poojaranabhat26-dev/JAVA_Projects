class Counter {
    static int count = 0; // Static member

    Counter() {
        count++; // Increments every time an object is made
    }

    static void showCount() { // Static method
        System.out.println("Total objects created: " + count);
    }
}

public class StaticLab {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        
        Counter.showCount(); // Calling via class name
    }
}