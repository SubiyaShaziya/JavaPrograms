package org.opencart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class Orange_dropdown {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[text()=' Login ']")).click();
        driver.findElement(By.xpath("//span[text()='Admin']")).click();
        WebElement ele=driver.findElement(By.xpath("//span[text()='Job ']"));
        ele.click();
        List<WebElement> all= driver.findElements(By.xpath("//ul[@class='oxd-dropdown-menu']"));
        for(WebElement op: all){
            System.out.println(op.getText());
            driver.quit();
        }


    }
}
