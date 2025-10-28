package July29;
import java.io.File;
import java.io.IOException;

public class FileDelete {
    public static void main(String[] args) throws IOException {
        String filePath = "C:\\STAD Solutions\\Java\\File Handling\\DemoFile.txt";
        File delFile = new File(filePath);
        // Attempt to delete the file
        if (delFile.delete()) {
            System.out.println("File deleted successfully: " + delFile.getName());
        } else {
            System.out.println("Could not delete the file or it may not exist.");
        }
        }
    }

//Create a new File if needed
    class CreateNewFile {

        public static void main(String[] args) throws IOException {
            String newFilePath = "C:\\STAD Solutions\\Java\\File Handling\\NewFile.txt";
            File fileObj = new File(newFilePath);

            if ((fileObj.createNewFile())){
                System.out.println("File Created at " + fileObj.getName());
        }
            else {
                throw new IOException();
            }
        }
}
