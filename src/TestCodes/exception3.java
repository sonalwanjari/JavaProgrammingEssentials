package TestCodes;

import java.io.*;

public class exception3 {
    public static void main(String[] args) throws IOException {
        FileReader file = new FileReader("mydata.txt");  // This line may throw IOException
        BufferedReader reader = new BufferedReader(file);

        String line = reader.readLine();
        System.out.println("Read line: " + line);

        reader.close();  // Always close the stream
    }
}

