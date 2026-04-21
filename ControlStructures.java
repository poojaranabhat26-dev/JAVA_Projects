// // public class bicte {
// //     public static void main(String[] args) {
// //         // Declaring a Constant
// //         final double PI = 3.14159;
        
// //         // Declaring various Data Types
// //         int radius = 5;               // Integer
// //         char unit = 'm';              // Character
// //         boolean isCircle = true;      // Boolean
// //         String shapeName = "Circle";  // Reference Type (String)
        
// //         double area = PI * radius * radius;
        
// //         System.out.println("Shape: " + shapeName);
// //         System.out.println("Radius: " + radius + unit);
// //         System.out.println("Area: " + area);
// //         System.out.println("Is it a circle? " + isCircle);
// //     }
// // }

// public class bicte {
//     public static void main(String[] args) {
//         int a = 20, b = 3;
        
//         // 1. Operators
//         System.out.println("Arithmetic: a % b = " + (a % b));
//         System.out.println("Relational: a > b is " + (a > b));
//         System.out.println("Logical: (a > b && b > 0) is " + (a > b && b > 0));
        
//         // 2. Type Conversion
//         // Implicit (Widening): int to double
//         double myDouble = a; 
        
//         // Explicit (Narrowing): double to int
//         double price = 99.99;
//         int roundedPrice = (int) price; 
        
//         System.out.println("Implicit Conversion (20 to double): " + myDouble);
//         System.out.println("Explicit Conversion (99.99 to int): " + roundedPrice);
//     }
// }

public class ControlStructures {
    public static void main(String[] args) {
        int number = 7;

        // Decision Making
        if (number % 2 == 0) {
            System.out.println(number + " is Even.");
        } else {
            System.out.println(number + " is Odd.");
        }

        // Loop Control: Print first 5 multiples of the number
        System.out.print("First 5 multiples: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print((number * i) + " ");
        }
    }
}
