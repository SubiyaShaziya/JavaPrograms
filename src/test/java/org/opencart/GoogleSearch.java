package org.opencart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class GoogleSearch {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("APjFqb")));
        WebElement ele= driver.findElement(By.id("APjFqb"));
        ele.sendKeys("selenium c");
        Thread.sleep(3000);
        List<WebElement> allElements= driver.findElements(By.xpath("//div[@class='aajZCb']"));
        for(WebElement op: allElements){
            System.out.println(op.getText());
        }
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//span[text()='selenium c'])[1]")).click();
        Thread.sleep(3000);

        driver.quit();

    }
}
