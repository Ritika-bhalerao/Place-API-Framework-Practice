package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

//import static java.lang.System.getProperty;

public class ConfigReader {

    private static final ConfigReader INSTANCE =
            new ConfigReader();

    private final Properties properties;

    private ConfigReader() {

        properties = new Properties();

        try (InputStream inputStream =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException(
                        "config.properties file not found");
            }

            properties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to load config.properties",
                    e);
        }
    }

    public static ConfigReader getInstance() {
        return INSTANCE;

    }

//    public String getProperty(String key) {
//        return properties.getProperty(key);
//    }
public String getBaseUrl() {
//    System.out.println("base.url = " +
//            properties.getProperty("base.url"));
    return properties.getProperty("base.url");



}

    public String getApiKey() {
//        System.out.println("api.key = " +
//                properties.getProperty("api.key"));
        return properties.getProperty("api.key");
    }
}