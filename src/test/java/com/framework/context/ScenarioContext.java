
package com.framework.context;

import org.openqa.selenium.WebDriver;
import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    private WebDriver driver;

    private final Map<String, Object> testContext = new HashMap<>();

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }
    public void setContext(String key, Object value) {
        testContext.put(key, value);
    }
    public Object getContext(String key) {
        return testContext.get(key);
    }
    public boolean containsContext(String key) {
        return testContext.containsKey(key);
    }

    public void removeContext(String key) {
        testContext.remove(key);
    }

    public Object getRequiredContext(String key) {

        if (!testContext.containsKey(key)) {
            throw new IllegalStateException(
                    "No value found in ScenarioContext for key: " + key
            );
        }

        return testContext.get(key);
    }

    public <T> T getRequiredContext(String key, Class<T> type) {

        Object value = getRequiredContext(key);

        if (!type.isInstance(value)) {
            throw new IllegalStateException(
                    "Context value for key '" + key
                            + "' is not of expected type: " + type.getSimpleName()
            );
        }

        return type.cast(value);
    }


    public void clearContext() {
        testContext.clear();
    }
}
