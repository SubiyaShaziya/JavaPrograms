package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Calender {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();

                driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");

                driver.findElement(By.id("datepicker")).click();

                String month = driver.findElement(By.className("ui-datepicker-month")).getText();
                String year = driver.findElement(By.className("ui-datepicker-year")).getText();

                System.out.println(month + " " + year);

                while (!(month.equals("December") && year.equals("2025"))) {
                    driver.findElement(By.xpath("//span[text()='Next']")).click();

                    // ✅ Update these using correct class names again
                    month = driver.findElement(By.className("ui-datepicker-month")).getText();
                    year = driver.findElement(By.className("ui-datepicker-year")).getText();

                    System.out.println(month + " " + year);
                }

                // ✅ Fix the XPath closing bracket
                driver.findElement(By.xpath("//a[text()='3']")).click();
Thread.sleep(5000);
                driver.quit();
            }
        }
