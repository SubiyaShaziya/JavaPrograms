package org.opencart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Flipkart_dropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.flipkart.com/");
        WebElement ele=driver.findElement(By.xpath("//span[text()='Fashion']"));
        Actions act= new Actions(driver);
        act.moveToElement(ele).perform();

        Thread.sleep(3000);

        driver.close();
    }
}
