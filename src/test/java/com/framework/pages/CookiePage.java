package com.framework.pages;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class CookiePage extends BasePage {

    private static final String COOKIE_PAGE_URL =
            "https://the-internet.herokuapp.com/";

    public CookiePage(WebDriver driver) {
        super(driver);
    }

    public void openCookiePage() {
        driver.get(COOKIE_PAGE_URL);
    }
    public void addBrowserCookie(String name, String value) {
        cookieUtils.addCookie(name, value);
    }

    public boolean isBrowserCookiePresent(String name) {
        return cookieUtils.isCookiePresent(name);
    }

    public String getBrowserCookieValue(String name) {
        return cookieUtils.getCookieValue(name);
    }

    public void deleteBrowserCookie(String name) {
        cookieUtils.deleteCookie(name);
    }

    public void deleteAllBrowserCookies() {
        cookieUtils.deleteAllCookies();
    }
    public Set<Cookie> getAllBrowserCookies() {
        return cookieUtils.getAllCookies();
    }
}