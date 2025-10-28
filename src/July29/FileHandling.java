package TestCodes;

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileHandling {

    public static void main(String[] args) {
        String ogPath = "C:\\STAD Solutions\\Java\\File Handling\\DemoFile.txt";
        String rnPath = "C:\\STAD Solutions\\Java\\File Handling\\DemoFile_Renamed.txt";

        File myFile = new File(ogPath);

        try {
            // Try creating the myFile
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
                writeData(myFile);     // writing after creation
                readData(myFile);      // reading immediately
            } else {
                System.out.println("File already exists. Deleting and recreating...");

                // Delete old myFile and recreate
                if (myFile.delete()) {
                    System.out.println("Old myFile removed.");
                    myFile.createNewFile();
                    writeData(myFile);
                    readData(myFile);
                } else {
                    System.out.println("Unable to delete the myFile. Exiting...");
                    return;
                }
            }

            // Show myFile details
            System.out.println("\nFile Info:");
            System.out.println("Length: " + myFile.length());
            System.out.println("Name: " + myFile.getName());
            System.out.println("Path: " + myFile.getAbsolutePath());

            // Rename the myFile
            File renamedFile = new File(rnPath);
            boolean renameSuccess = myFile.renameTo(renamedFile);

            if (renameSuccess) {
                System.out.println("File renamed successfully to: " + renamedFile.getName());
            } else {
                System.out.println("Rename operation failed.");
            }

        } catch (IOException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }

    // Function to write data into the file
    private static void writeData(File file) throws IOException {
        FileWriter writer = new FileWriter(file);
        writer.write("This file was created for testing file handling in Java.");
        writer.close();
        System.out.println("Data written to file.");
    }

    // Function to read data from the file
    private static void readData(File file) throws IOException {
        FileReader reader = new FileReader(file);
        int ch;
        System.out.print("Reading content: ");
        while ((ch = reader.read()) != -1) {
            System.out.print((char) ch);
        }
        reader.close();
        System.out.println(); // For new line
    }
}
