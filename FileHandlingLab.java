import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandlingLab {
    public static void main(String[] args) {
        String fileName = "student_record.txt";

        // 1. Writing to a File
        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write("Course: Java Programming\n");
            writer.write("Code: ICT. Ed 455\n");
            writer.write("Level: Bachelor");
            writer.close();
            System.out.println("Successfully written to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred during writing.");
            e.printStackTrace();
        }

        // 2. Reading from the File
        System.out.println("\n--- Reading File Content ---");
        try {
            File myFile = new File(fileName);
            Scanner reader = new Scanner(myFile);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("An error occurred during reading.");
            e.printStackTrace();
        }
    }
}