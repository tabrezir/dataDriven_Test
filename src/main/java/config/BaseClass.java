package config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;


public class BaseClass {
    private static WebDriver driver;
    public static Properties prop;
    public static Properties testData;

    public static WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("Driver is null. Call setDriver() first.");
        }
        return driver;
    }

    public static void setDriver() throws InterruptedException {
        WebDriverManager.chromedriver().setup();  // set up the latest version of chrome browser.
        driver = new ChromeDriver();  //opening chrome
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("D:\\QA\\IntelliJ\\unsecured_app\\src\\test\\resources\\user-details-form-v2.html");

        Thread.sleep(5000);
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

}
