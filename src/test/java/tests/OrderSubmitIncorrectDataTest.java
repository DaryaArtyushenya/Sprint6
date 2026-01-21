package tests;

import data.ButtonType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.MainPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderSubmitIncorrectDataTest {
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
    @ParameterizedTest
    @MethodSource("getIncorrectOrderData")
    void incorrectOrderDataTest(ButtonType buttonType, String name, String surName, String address, String metroStation, String phone){
        if(buttonType==ButtonType.TOP){
            mainPageObj.clickOrderButton();
        } if (buttonType==ButtonType.MIDDLE){
            mainPageObj.clickMiddleOrderButton();
        }
        mainPageObj.filInOrderFormPage1(name, surName, address, metroStation, phone);
        assertEquals("Введите корректное имя", driver.findElement(mainPageObj.getIncorrectNameMessage()).getText());
        assertEquals("Введите корректную фамилию", driver.findElement(mainPageObj.getIncorrectSurNameMessage()).getText());
        assertEquals("Введите корректный адрес", driver.findElement(mainPageObj.getIncorrectAddressMessage()).getText());
        assertEquals("Выберите станцию", driver.findElement(mainPageObj.getIncorrectMetroMessage()).getText());
        assertEquals("Введите корректный номер", driver.findElement(mainPageObj.getIncorrectPhoneMessage()).getText());


    }

    private static Stream<Arguments> getIncorrectOrderData() {
        return Stream.of(
                Arguments.of(ButtonType.MIDDLE, "Иfjnvkмя", "rfverv", "ervrevrev", "Черкизовская", "111111", "31.01.2026", "сутки", "чёрный жемчуг", "комментарий"),
                Arguments.of( ButtonType.TOP, "", "", "", "", "", "05.02.2026", "трое суток", "серая безысходность", "комментарий2")
        );
    }
    @AfterEach
    void quitBrowser(){
        driver.quit();
    }
}
