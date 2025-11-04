package base;




    import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;

import java.net.URL;

    public class BaseTest2 {

        protected ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<>();

        @Parameters({"browser", "browserVersion", "os", "osVersion"})
        @BeforeMethod
        public void setUp(String browser, String browserVersion, String os, String osVersion) throws Exception {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("browserName", browser);
            caps.setCapability("browserVersion", browserVersion);
            caps.setCapability("os", os);
            caps.setCapability("osVersion", osVersion);

            String USERNAME = "Yfirdose_pdBHO6";
            String ACCESS_KEY = "PSgXe6HBPPYWvmzLYX2p";

            String URL = "https://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub";
            driver.set(new RemoteWebDriver(new URL(URL), caps));
        }

        public WebDriver getDriver() {
            return driver.get();
        }

        @AfterMethod
        public void tearDown() {
            getDriver().quit();
        }
    }


