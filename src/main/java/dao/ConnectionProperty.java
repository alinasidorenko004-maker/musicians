package dao;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConnectionProperty {

    private static final Properties props = new Properties();

    static {
        try {
            InputStream is = ConnectionProperty.class
                    .getClassLoader()
                    .getResourceAsStream("config/config.properties");

            if (is == null) {
                throw new RuntimeException("config.properties не найден");
            }

            props.load(is);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getProperty(String key) {
        return props.getProperty(key);
    }
}