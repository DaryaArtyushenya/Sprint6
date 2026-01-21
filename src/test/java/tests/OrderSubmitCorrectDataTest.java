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
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderSubmitCorrectDataTest {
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
    @MethodSource("getOrderData")
    void placeOrderTest(ButtonType buttonType, String name, String surName, String address, String metroStation, String phone, String dateTime, String rentalPeriod, String color, String comment ){
        if(buttonType==ButtonType.TOP){
            mainPageObj.clickOrderButton();
        } if (buttonType==ButtonType.MIDDLE){
            mainPageObj.clickMiddleOrderButton();
        }
        mainPageObj.filInOrderFormPage1(name, surName, address, metroStation, phone);
        mainPageObj.clickNextButton();
        mainPageObj.fillInOrderFormPage2(dateTime, rentalPeriod, color, comment);
        mainPageObj.clickFinalOrderButton();
        mainPageObj.waitModalWindow();
        assertEquals("Хотите оформить заказ?",driver.findElement(mainPageObj.getConfirmOrderWindow()).getText().trim());
        mainPageObj.clickYesButtonToConfirmOrder();
        assertTrue(driver.findElement(mainPageObj.getWindowThatOrderSubmit()).getText().contains("Заказ оформлен"));

    }

    private static Stream<Arguments> getOrderData() {
        return Stream.of(
                Arguments.of(ButtonType.TOP, "Имя", "Фамилия", "Тверская улица, д.1, кв. 123", "Черкизовская", "77777777777", "31.01.2026", "сутки", "чёрный жемчуг", "комментарий"),
                Arguments.of( ButtonType.MIDDLE,"Дарья", "МояФамилия", "Ленина, д.33, кв. 12", "Сокольники", "77777777779", "05.02.2026", "трое суток", "серая безысходность", "комментарий2")
        );
    }
    @AfterEach
    void quitBrowser(){
        driver.quit();
    }
}
