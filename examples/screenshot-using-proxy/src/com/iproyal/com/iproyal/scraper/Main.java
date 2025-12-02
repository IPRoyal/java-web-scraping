package com.iproyal.com.iproyal.scraper;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.Proxy;

import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions();

            launchOptions.setProxy(
                    new Proxy("http://geo.iproyal.com:12321")
                            .setUsername("username")
                            .setPassword("password")
            );

            try (Browser browser = playwright.chromium().launch(launchOptions)) {
                BrowserContext context = browser.newContext();

                Page page = context.newPage();
                page.navigate("https://ipv4.icanhazip.com/");
                page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshot-" + playwright.chromium().name() + ".png")));

                System.out.println("Screenshot taken");

                context.close();
            }
        }
    }
}