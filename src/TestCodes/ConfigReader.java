package TestCodes;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
        public static void main(String[] args) {
            Properties myProp = new Properties();

            try (FileInputStream testFileConfig = new FileInputStream("src/TestCodes/config.properties")) {

                myProp.load(testFileConfig);

                String dbUrl = myProp.getProperty("db.url");
                String api = myProp.getProperty("api.test.post");

                System.out.println("DB URL: " + dbUrl);
                System.out.println("API: " + api);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

