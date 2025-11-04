package org.opencart;

import io.cucumber.java.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;


public class Sfg  {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        System.out.println("Page Title: " + driver.getTitle());
        //driver.quit();

        TakesScreenshot ts=(TakesScreenshot) driver;
        File sourcefile= ts.getScreenshotAs(OutputType.FILE );
        File targetfile=new File(System.getProperty("user.dir")+"/src/Screenshots/OrangeHRM2.png");
        sourcefile.renameTo(targetfile);

        }

    }

