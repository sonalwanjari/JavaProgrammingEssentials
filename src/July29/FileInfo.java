package July29;
import java.io.File;

public class FileInfo {
    public static void main(String[] args) {
        String oldPath = "C:\\STAD Solutions\\Java\\File Handling\\DemoFile.txt";
        String newPath = "C:\\STAD Solutions\\Java\\File Handling\\RenamedDemoFile.txt";

        //Creates a File object representing the existing file on disk
        File oldFile = new File(oldPath);
        File newFile = new File(newPath);

        // Renaming the file
        if (oldFile.renameTo(newFile)) {  // using rename to function
            System.out.println("File renamed successfully to: " + newFile.getName());

            // Showing file info after rename
            System.out.println("Exists? " + oldFile.exists());
            System.out.println("\nFile Created with :");
            System.out.println("Name: " + newFile.getName());
            System.out.println("Absolute Path: " + newFile.getAbsolutePath());
            System.out.println("File Size (bytes): " + newFile.length());

        } else {
            System.out.println("Rename ERROR !!! \n File may not exist or it's renamed and path is incorrect.");
        }
    }
}
