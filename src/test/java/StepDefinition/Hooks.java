package StepDefinition;
import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseTest {
    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "Chrome");
        String browserVersion = System.getProperty("browser_version", "latest");
        String os = System.getProperty("os", "Windows");
        String osVersion = System.getProperty("os_version", "11");

        BaseTest base = new BaseTest();
        base.launchBrowserStack(browser, browserVersion, os, osVersion);
    }




    @After
    public void tearDown() {
        quitBrowser();
    }
}

