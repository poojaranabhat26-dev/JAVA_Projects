public class ArrayStringLab {
    public static void main(String[] args) {
        // Array Manipulation: Finding the sum of elements
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        
        // String Manipulation
        String text = "Java Programming";
        String upper = text.toUpperCase();
        String sub = text.substring(0, 4);
        
        System.out.println("Array Sum: " + sum);
        System.out.println("Uppercase String: " + upper);
        System.out.println("Extracted Word: " + sub);
    }
}