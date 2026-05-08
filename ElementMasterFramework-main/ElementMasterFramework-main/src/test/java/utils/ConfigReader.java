package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    Properties properties;

    public ConfigReader() {

        try {
            FileInputStream fis =
                    new FileInputStream("src/test/resources/config.properties");

            properties = new Properties();
            properties.load(fis);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getBrowser() {
        return properties.getProperty("browser");
    }

    public String getBaseUrl() {
        return properties.getProperty("baseUrl");
    }

    public int getTimeout() {
        return Integer.parseInt(properties.getProperty("timeout"));
    }
}