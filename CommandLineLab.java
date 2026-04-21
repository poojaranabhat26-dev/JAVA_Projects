public class CommandLineLab {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println("Argument received: " + args[0]);
            System.out.println("Total arguments: " + args.length);
        } else {
            System.out.println("No command line arguments found.");
        }
    }
}