package org.opencart;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Amazon_search {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();;
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("sofa set 5 seater");
        driver.findElement(By.id("nav-search-submit-button")).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement ele= driver.findElement(By.xpath("//span[contains(text(),'FURNY Dorano 5 Seater Fabric Premium 3+2 Sofa Set ')]"));
        js.executeScript("arguments[0].scrollIntoView(true);", ele);
        ele.click();
        Thread.sleep(5000);
        //String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        List<String> windowID = new ArrayList<>(allWindows);
        String parentID= windowID.get(0);
        String childID= windowID.get(1);


        for (String windowHandle : windowID) {
            driver.switchTo().window(childID);

            driver.findElement(By.xpath("//input[@id='add-to-cart-button']")).click();
            break;
            }


        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[normalize-space()='Added to cart']")));
        WebElement text= driver.findElement(By.xpath("//h1[normalize-space()='Added to cart']"));
        System.out.println(text.getText());



//        Set<String> windowID = driver.getWindowHandles();
//        List<String> windowIDS = new ArrayList<>(windowID);
//        String childID = windowIDS.get(1);
//        //for(String win: windowID){
//        driver.switchTo().window(childID);
//        driver.findElement(By.id("add-to-cart-button")).click();
driver.quit();}}

