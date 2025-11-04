package tests;

import base.BaseTest;
import base.BaseTest2;
import org.testng.annotations.Test;
import Pages.GoogleHomePage;

import static java.sql.DriverManager.getDriver;

public class GoogleSearchTest extends BaseTest2 {

    @Test
    public void searchOpenAI() {
        getDriver().get("https://www.google.com");
        GoogleHomePage google = new GoogleHomePage(getDriver());
        google.enterSearchText("OpenAI");
        google.submitSearch();
        System.out.println("Page Title: " + getDriver().getTitle());
    }
}

