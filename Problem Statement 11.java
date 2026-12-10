Problem Statement 11:
11. Write a program to demonstrate various file I/O operations.

Code:
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileIODemonstration {
    public static void main(String[] args) {
        String fileName = "demo_file.txt";

        try {
            File file = new File(fileName);
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }

            FileWriter writer = new FileWriter(fileName);
            writer.write("This is a demonstration of File I/O operations in Java.\n");
            writer.write("Writing data to the file is successful.");
            writer.close();
            System.out.println("Data written to the file successfully.");

            System.out.println("\nReading from the file:");
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }
            reader.close();

            if (file.delete()) {
                System.out.println("\nFile deleted successfully: " + file.getName());
            } else {
                System.out.println("\nFailed to delete the file.");
            }

        } catch (IOException e) {
            System.out.println("An error occurred during File I/O operations.");
            e.printStackTrace();
        }
    }
}


