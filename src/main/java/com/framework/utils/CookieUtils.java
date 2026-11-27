package com.framework.utils;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class CookieUtils {

    private final WebDriver driver;

    public Set<Cookie> getAllCookies() {

        return driver.manage().getCookies();
    }

    public void addCookie(String name, String value) {

        Cookie cookie = new Cookie(name, value);

        driver.manage().addCookie(cookie);
    }
    public void deleteCookie(String cookieName) {

        driver.manage().deleteCookieNamed(cookieName);
    }
    public void deleteAllCookies() {

        driver.manage().deleteAllCookies();
    }

    public boolean isCookiePresent(String cookieName) {

        return driver.manage()
                .getCookieNamed(cookieName) != null;
    }
    public String getCookieValue(String cookieName) {

        Cookie cookie = driver.manage()
                .getCookieNamed(cookieName);

        if (cookie == null) {
            return null;
        }

        return cookie.getValue();
    }

    public CookieUtils(WebDriver driver) {
        this.driver = driver;
    }
}