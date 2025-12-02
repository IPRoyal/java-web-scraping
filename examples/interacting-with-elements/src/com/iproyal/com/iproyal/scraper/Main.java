package com.iproyal.com.iproyal.scraper;
import com.microsoft.playwright.*;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions();

            try (Browser browser = playwright.chromium().launch(launchOptions)) {
                BrowserContext context = browser.newContext();

                Page page = context.newPage();
                page.navigate("https://playwright.dev/java/");

                page.locator(".DocSearch-Button").click();
                page.locator("#docsearch-input").fill("test");

                page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshot-1.png")));

                System.out.println("Screenshot taken");

                context.close();
            }
        }
    }
}