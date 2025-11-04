package org.opencart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import io.github.bonigarcia.wdm.WebDriverManager;


public class Basetest {

    public static class BaseTest {
        public static WebDriver driver;

        public void initializeDriver(String browserName) {
            if (browserName.equalsIgnoreCase("chrome")) {
                //WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
            }
            // Add Firefox, Edge, etc. here
            driver.manage().window().maximize();
        }

        public static void quitDriver() {
            if (driver != null) {
                driver.quit();
            }
        }
    }

}
