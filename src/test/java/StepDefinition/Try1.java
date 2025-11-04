package StepDefinition;

import base.BaseTest;
import io.cucumber.java.en.Given;

public class Try1 extends BaseTest {

        @Given("user opens application")
        public void userOpensApp() throws InterruptedException {
            driver.get("https://www.browserstack.com/");
            Thread.sleep(3000);
            System.out.println("Title: " + driver.getTitle());
        }
    }


