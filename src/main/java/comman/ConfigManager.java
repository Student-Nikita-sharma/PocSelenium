package comman;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigManager {

    public static String readConfigFile(String keyName) throws Exception {
        Properties properties = new Properties();
        FileInputStream fileinput  = new FileInputStream(".\\src\\main\\resources\\config.properties");
        properties.load(fileinput);
        return properties.getProperty(keyName);
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Username value---->" + readConfigFile("USERNAME"));
        System.out.println("Password  value---->" + readConfigFile("PASSWORD"));
    }
}




