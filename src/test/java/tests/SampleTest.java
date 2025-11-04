package tests;


import base.BaseTest2;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class SampleTest extends BaseTest2 {

    @Test
    public void testGoogleSearch() {
        getDriver().get("https://www.google.com");
        getDriver().findElement(By.name("q")).sendKeys("OpenAI");
        getDriver().findElement(By.name("q")).submit();
        System.out.println("Title: " + getDriver().getTitle());
    }
}


