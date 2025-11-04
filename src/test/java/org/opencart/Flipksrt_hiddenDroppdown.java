package org.opencart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Flipksrt_hiddenDroppdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.flipkart.com/");

        WebElement search=driver.findElement(By.className("Pke_EE"));
        search.click();
        search.sendKeys("iphone");

Thread.sleep(4000);
        String pageSource = driver.getPageSource();
        System.out.println(pageSource);

    }
}