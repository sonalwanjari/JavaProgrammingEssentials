package TestCodes;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FilesReadWrite {
    public static void createFiles(String filePath)  {

        File myFile = new File(filePath);
        //checking if file already existed-

        try {
            if (myFile.createNewFile()) {
                System.out.println("File created" + myFile.getName());
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void writeFile(String filePath) throws IOException {

        FileWriter myText = new FileWriter(filePath);
        myText.write(" This is Java Handling Practice ");
        myText.close();
        System.out.println(" Check your file now ");
    }

    private static void readFile(String filePath) throws IOException {

        try {
            FileReader myRead = new FileReader(filePath);
            int t;
            while ((t = myRead.read()) != -1) {
                System.out.print((char) t);
            }
        } catch (IOException e) {
            System.out.println("Error in file reading" + e.getMessage());;
        }
        }

    public static void main(String[] args) throws IOException {

        String path1 = "C:\\STAD Solutions\\Java\\File Handling\\DummyTextFile.txt";

        String path2 = "C:\\STAD Solutions\\Java\\File Handling\\Dummy File 2.txt";

      //  createFiles(filePath);

        writeFile(path2);

        readFile(path2);



    }


}
