package web.utils.config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private static Properties properties;

    static {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Cannot read config file ");
        }
    }

    public static String getKey(String key){
        return properties.getProperty(key);
    }

    public static Boolean getBoolean(String key){
        return Boolean.parseBoolean(properties.getProperty(key));
    }
}
