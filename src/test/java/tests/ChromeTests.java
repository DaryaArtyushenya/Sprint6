package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ChromeTests {
    WebDriver driver = new ChromeDriver();
    MainPage mainPageObj = new MainPage(driver);
    @BeforeEach
    public void setUp() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
        mainPageObj.clickCookieButton();
    }

    @Test
    public void checkFaq(){
        mainPageObj.scrollToFaq();
        List<WebElement> accordionList = mainPageObj.returnAccordionButtons();
        List<String> actualTestAccordionPanel = new ArrayList<>();
        List<String> expectedTextAccordionPanel = new ArrayList<>();
        expectedTextAccordionPanel.add("Сутки — 400 рублей. Оплата курьеру — наличными или картой.");
        expectedTextAccordionPanel.add("Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.");
        expectedTextAccordionPanel.add("Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.");
        expectedTextAccordionPanel.add("Только начиная с завтрашнего дня. Но скоро станем расторопнее.");
        expectedTextAccordionPanel.add("Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.");
        expectedTextAccordionPanel.add("Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.");
        expectedTextAccordionPanel.add("Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.");
        expectedTextAccordionPanel.add("Да, обязательно. Всем самокатов! И Москве, и Московской области.");

        for(WebElement item: accordionList){
            item.click();
            String expected1 = item.getAttribute("aria-expanded");
            assertEquals("true", expected1);
            String panelId = item.getAttribute("aria-controls");
            actualTestAccordionPanel.add(driver.findElement(By.id(panelId)).getText());
        }
        assertEquals(expectedTextAccordionPanel, actualTestAccordionPanel);
    }
    @Test
    public void clickToLogoRedirectHome(){
        mainPageObj.clickToLogo();
        String actualUrl = driver.getCurrentUrl();
        mainPageObj.waitHomeUrlToBe();
        assertEquals("https://qa-scooter.praktikum-services.ru/", actualUrl);
    }
    @Test
    public void clickToYandexLogoRedirectDzen(){
        mainPageObj.clickToYandexLogo();
        for (String window : driver.getWindowHandles()) {
            driver.switchTo().window(window);
        }
        mainPageObj.waitYandexUrlToBe();
        assertTrue(driver.getCurrentUrl().contains("https://dzen.ru"));
    }
    @Test
    public void caseWhenOrderNoFound(){
        mainPageObj.checkOrderStatus();
        String altActual = driver.findElement(mainPageObj.getNotFoundImage()).getAttribute("alt");
        assertEquals("Not found", altActual);
    }
    @ParameterizedTest
    @MethodSource("getOrderData")
    public void placeOrder(String buttonType,String name, String surName, String address, String metroStation, String phone, String dateTime,String rentalPeriod, String color, String comment ){
        if(buttonType.equals("top")){
            mainPageObj.clickOrderButton();
        } if (buttonType.equals("middle")){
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
                Arguments.of("top","Имя", "Фамилия", "Тверская улица, д.1, кв. 123", "Черкизовская", "77777777777", "31.01.2026", "сутки", "чёрный жемчуг", "комментарий"),
                Arguments.of("middle", "Дарья", "МояФамилия", "Ленина, д.33, кв. 12", "Сокольники", "77777777779", "05.02.2026", "трое суток", "серая безысходность", "комментарий2")
        );
    }

    @ParameterizedTest
    @MethodSource("getIncorrectOrderData")
    public void incorrectOrderData(String buttonType, String name, String surName, String address, String metroStation, String phone){
        if(buttonType.equals("top")){
            mainPageObj.clickOrderButton();
        } if (buttonType.equals("middle")){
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
                Arguments.of("top","Иfjnvkмя", "rfverv", "ervrevrev", "Черкизовская", "111111", "31.01.2026", "сутки", "чёрный жемчуг", "комментарий"),
                Arguments.of("middle", "", "", "", "", "", "05.02.2026", "трое суток", "серая безысходность", "комментарий2")
        );
    }

    @AfterEach
    public void quitBrowser(){
        driver.quit();
    }

}
