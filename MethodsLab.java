public class MethodsLab {
    // Method with no return value
    static void greet() {
        System.out.println("I am Puja RanaBhat");
        System.out.println("I am Nikita Uprety");
    }

    // Method with parameters and return value
    static int add(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        greet();
        int result = add(15, 25);
        System.out.println("Sum of 15 and 25 is: " + result);
    }
}