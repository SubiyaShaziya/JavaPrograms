package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;
import java.util.HashMap;

public class BaseTest {
    public static WebDriver driver;

    public void launchBrowserStack(String browser, String browserVersion, String os, String osVersion) {
        try {
            DesiredCapabilities caps = getDesiredCapabilities();
            System.out.println("Browser: " + browser);
            System.out.println("Browser Version: " + browserVersion);
            System.out.println("OS: " + os);
            System.out.println("OS Version: " + osVersion);


            String username = System.getProperty("bs_username", "firdose_pdBHO6");
            String accessKey = System.getProperty("bs_access_key", "PSgXe6HBPPYWvmzLYX2p");

            driver = new RemoteWebDriver(
                    new URL("https://" + username + ":" + accessKey + "@hub-cloud.browserstack.com/wd/hub"),
                    caps
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static DesiredCapabilities getDesiredCapabilities() {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", "Chrome");
        caps.setCapability("browserVersion", "latest");
        HashMap<String, Object> browserstackOptions = new HashMap<>();
        browserstackOptions.put("os", "Windows");
        browserstackOptions.put("osVersion", "11");
        browserstackOptions.put("projectName", "Cross Browser Cucumber");
        browserstackOptions.put("buildName", "Build 1.0");
        browserstackOptions.put("sessionName", "Cross Browser Test");
        browserstackOptions.put("seleniumVersion", "4.32.0");

        caps.setCapability("bstack:options", browserstackOptions);
        return caps;
    }

    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
