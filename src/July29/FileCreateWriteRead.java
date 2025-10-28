package July29;

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileCreateWriteRead {
    public static void main(String[] args) {
        String filePath = "C:\\STAD Solutions\\Java\\File Handling\\DemoFile.txt";
        File myFile = new File(filePath);

        try {
            //  1: File creation
            if (myFile.createNewFile()) {
                System.out.println("New file created: " + myFile.getName());
            } else {
                System.out.println("File already exists. Use Write function");
            }

            // 2: Writing to file
            FileWriter writer = new FileWriter(myFile);
            writer.write("This file was created for testing file handling in Java.");
            writer.close();
            System.out.println("Data written to file.");

            // 3: Reading from file
            FileReader reader = new FileReader(myFile);
            System.out.println("Printing the data inside -> "+myFile.getName());
            int read;
            while ((read = reader.read()) != -1) {
                System.out.print((char) read);
            }


        } catch (IOException e) {
            System.out.println("Error occurred in File Handling: " + e.getMessage());
        }
    }
}
