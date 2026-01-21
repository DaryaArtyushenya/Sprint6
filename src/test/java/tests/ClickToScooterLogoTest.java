package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClickToScooterLogoTest {
    WebDriver driver;
    MainPage mainPageObj;
    String browser = System.getProperty("browser", "chrome");
    @BeforeEach
         void setUp(){
        if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            driver = new ChromeDriver();
        }
        driver.get("https://qa-scooter.praktikum-services.ru/");
        mainPageObj = new MainPage(driver);
        mainPageObj.clickCookieButton();
    }

    @Test
     void clickToScooterLogoTest(){
        mainPageObj.clickToLogo();
        String actualUrl = driver.getCurrentUrl();
        mainPageObj.waitHomeUrlToBe();
        assertEquals("https://qa-scooter.praktikum-services.ru/", actualUrl);
    }

    @AfterEach
    void quitBrowser(){
        driver.quit();
    }
}
