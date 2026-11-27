
package com.framework.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestDataReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = TestDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata.properties")) {

            if (input == null) {
                throw new RuntimeException(
                        "Unable to find testdata.properties"
                );
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to load test data properties", e
            );
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException(
                    "Test data property is missing or empty: " + key
            );
        }

        return value;
    }
}
