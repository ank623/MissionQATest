package mission;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class LoadProp {
    public static Properties prop;

    static {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream("src\\test\\java\\TestData\\TestData.properties");
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load properties file.");
        }
    }

    public static String getProperty(String key) {
        if (prop == null) {
            throw new IllegalStateException("Properties file not loaded.");
        }
        return prop.getProperty(key);
    }
}
