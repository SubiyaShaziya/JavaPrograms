package StepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginMultipleInputs {
        WebDriver driver;

        @Before
        public void setup() {
            driver = new ChromeDriver(); // ✅ Initialize class-level driver correctly
            driver.manage().window().maximize();
        }

        @After
        public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }

        @Given("I am on loginpage")
        public void i_am_on_loginpage() throws InterruptedException {
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            Thread.sleep(5000);
        }

        @When("I enter {string} and {string}")
        public void i_enter_username_and_password(String username, String password) throws InterruptedException {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
            usernameField.sendKeys(username);
            driver.findElement(By.name("password")).sendKeys(password);
            Thread.sleep(3000);
        }

        @And("I click on login button")
        public void i_click_on_login_button() throws InterruptedException {
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
            Thread.sleep(3000);

        }

        @Then("I should be try to login")
        public void i_should_be_try_to_login() throws InterruptedException {
            System.out.println(driver.getTitle());
            Thread.sleep(3000);

        }
    }
