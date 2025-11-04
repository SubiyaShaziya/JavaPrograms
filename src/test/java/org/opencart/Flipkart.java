package org.opencart;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Flipkart {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(7));
        driver.get("https://www.flipkart.com/");
        driver.findElement(By.className("Pke_EE")).sendKeys("samsung s24 ultra");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        JavascriptExecutor js=(JavascriptExecutor) driver;
        WebElement element= driver.findElement(By.xpath("//div[text()='SAMSUNG Galaxy S24 Ultra 5G (Titanium Yellow, 256 GB)']"));
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);
        //element.click();
          Thread.sleep(3000);
          Set<String> winID=driver.getWindowHandles();
        List<String> windowIDS= new ArrayList<>(winID);
        String parent= windowIDS.get(0);
        String child= windowIDS.get(1);
        for(String IDS: windowIDS){
            driver.switchTo().window(child);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='VU-ZEz']")));
            driver.findElement(By.xpath("//a[normalize-space()='512 GB']")).click();
            js.executeScript("window.scrollBy(0,1500)","");
            Thread.sleep(3000);
            driver.findElement(By.xpath("//button[text()='Buy Now']")).click();
            Thread.sleep(3000);
            driver.quit();
        }
    }
}
