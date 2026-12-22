package org.example.StepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Hooks {
    public static WebDriver driver;
    public static WebDriverWait wait;

    @Before
    public static void open_browser(){
        // Selenium Manager (built into Selenium 4.6+) downloads the matching driver automatically.
        // Run headless in CI with: mvn test -Dheadless=true
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        driver = new ChromeDriver(options);
        if (!headless) {
            // maximize() shrinks a headless window to 800x600, which switches the site to its mobile menu
            driver.manage().window().maximize();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Explicit wait used in place of fixed sleeps. It returns as soon as the
     * condition holds, or after the timeout. On timeout the step carries on, as it did after the
     * fixed sleep, so the step's own assertions still decide whether it passes or fails.
     */
    public static void waitFor(ExpectedCondition<?> condition) {
        try {
            wait.until(condition);
        } catch (TimeoutException ignored) {
            // same behaviour as the original sleep: continue and let the assertions report
        }
    }

    @After
    public static void quit_browser(){
        if (driver != null) {
            driver.quit();
        }
    }
}
