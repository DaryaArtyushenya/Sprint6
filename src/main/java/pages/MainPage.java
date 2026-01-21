package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;
    //локатор для кнопки согласия с куки
    private By cookieAgreeButton =By.className("App_CookieButton__3cvqF");
    //FAQ блок
    private By faqBlock = By.className("Home_FAQ__3uVm4");
    //аккордеоны кнопки
    private By accordionButton = By.className("accordion__button");
    //верхняя кнопка оформления заказа
    private By orderButton = By.className("Button_Button__ra12g");
    //нижняя кнопка оформления заказа
    private By middleOrderButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");
    //локатор поля Имя
    private By nameField = By.xpath("//input[@placeholder='* Имя']");
    //локатор поля Фамилия
    private By surNameField = By.xpath("//input[@placeholder='* Фамилия']");
    //локатор поля Адресс
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    //локатор поля Станция метро
    private By metroField = By.className("select-search__input");
    //локатор поля телефон
    private By phoneField =By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    //локатор для кнопки Далее на форме "Для кого самокат"
    private By nextButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");
    //локатор дата/время
    private By dateTimeField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    //локатор дропдауна Срок аренды
    private By rentalPeriodDropDown = By.className("Dropdown-control");
    //локатор опций в дропдауне
    private By rentalPeriodDropdownOption = By.className("Dropdown-option");
    //локатор чекбокса выбора цвета
    private By colorField = By.className("Checkbox_Label__3wxSf");
    //локатор поля комментарий
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    //финальная кнопка Заказать
    private By finallOrderButton = By.xpath("//div[@class='Order_Buttons__1xGrp']//button[text()='Заказать']");
    //локатор для модального окна подтверждения заказа
    private By confirmOrderWindow = By.cssSelector(".Order_ModalHeader__3FDaJ");
    public By getConfirmOrderWindow() {
        return confirmOrderWindow;
    }
    //локатор для кнопки ДА
    private By yesAnswerOnConfirmOrder = By.xpath(".//button[contains(@class, 'Button_Middle__1CSJM') and text()='Да']");
    //локатор для модального окна, сообщающего, что заказ оформлен
    private By windowThatOrderSubmit = By.cssSelector(".Order_ModalHeader__3FDaJ");
    public By getWindowThatOrderSubmit() {
        return windowThatOrderSubmit;
    }


//локаторы для доп заданий

    //ошибка на поле Имя
    private By incorrectNameMessage = By.cssSelector(".Input_ErrorMessage__3HvIb.Input_Visible___syz6");

    public By getIncorrectNameMessage() {
        return incorrectNameMessage;
    }

    //Локатор ошибки на поле Фамилия
    private By incorrectSurNameMessage = By.cssSelector(".Input_ErrorMessage__3HvIb.Input_Visible___syz6");

    public By getIncorrectSurNameMessage() {
        return incorrectSurNameMessage;
    }

    //Локатор ошибки на поле Адрес
    private By incorrectAddressMessage = By.cssSelector("Input_ErrorMessage__3HvIb Input_Visible___syz6");

    public By getIncorrectAddressMessage() {
        return incorrectAddressMessage;
    }

    //Локатор ошибки на поле станции метро
    private By incorrectMetroMessage = By.cssSelector(".Order_MetroError__1BtZb");

    public By getIncorrectMetroMessage() {
        return incorrectMetroMessage;
    }

    //Локатор ошибки на поле Телефон
    private By incorrectPhoneMessage = By.cssSelector(".Input_ErrorMessage__3HvIb.Input_Visible___syz6");

    public By getIncorrectPhoneMessage() {
        return incorrectPhoneMessage;
    }

    //Локатор для логотипа Самокат
    private By logoScooter = By.className("Header_LogoScooter__3lsAR");
    //локатор для лого Яндекса
    private By logoYandex = By.className("Header_LogoYandex__3TSOI");
    //Локатор для кнопки Статус заказа
    private By checkOrderStatusButton = By.className("Header_Link__1TAG7");
    //локатор для формы ввода номера заказ
    private By textFieldToTrackOrder = By.cssSelector(".Input_Input__1iN_Z.Header_Input__xIoUq");
    //локатор для кнопки Гоу при проверке статуса заказа
    private By goButtonToCHeckOrderStatus= By.cssSelector(".Button_Button__ra12g.Header_Button__28dPO");
    //локатор для картинки, что заказ не найден
    private By notFoundImage = By.xpath("//img[@alt='Not found']");

    public By getNotFoundImage() {
        return notFoundImage;
    }

    public MainPage(WebDriver driver){
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void clickCookieButton(){
        driver.findElement(cookieAgreeButton).click();
    }
    public void scrollToFaq(){
       wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(faqBlock));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();",driver.findElement(faqBlock));
    }

    public List<WebElement> returnAccordionButtons(){
        List<WebElement> accordionList;
        accordionList = driver.findElements(accordionButton);
        return accordionList;
    }
    public void clickOrderButton(){
        driver.findElement(orderButton).click();
    }
    public void clickMiddleOrderButton(){
        driver.findElement(middleOrderButton).click();
    }

    public void filInOrderFormPage1(String name, String surName, String address, String metroStation, String phone){
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surNameField).sendKeys(surName);
        driver.findElement(addressField).sendKeys(address);
        selectMetroStation(metroStation);
        driver.findElement(phoneField).sendKeys(phone);
    }
public void selectMetroStation(String metroStation){

    driver.findElement(metroField).click();
    driver.findElement(metroField).clear();
    driver.findElement(metroField).sendKeys(metroStation);
    By stationOption = By.xpath("//ul[@class='select-search__options']//li//div[contains(text(),'" + metroStation + "')]");
    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(stationOption));
    option.click();
}
    public void clickNextButton(){
        driver.findElement(nextButton).click();
    }

    public void fillInOrderFormPage2(String dateTime,String rentalPeriod, String color, String comment){
        wait.until(ExpectedConditions.visibilityOfElementLocated(dateTimeField));
        driver.findElement(dateTimeField).sendKeys(dateTime, Keys.ENTER);
        wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodDropDown));
        selectRentalPeriod(rentalPeriod);
        selectCheckbox(color);
        driver.findElement(commentField).sendKeys(comment);
    }
    public void selectRentalPeriod(String rentalPeriod){
        wait.until(ExpectedConditions.elementToBeClickable(rentalPeriodDropDown));
        driver.findElement(rentalPeriodDropDown).click();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(rentalPeriodDropdownOption));
        List<WebElement> rentalPeriodOptions= driver.findElements(rentalPeriodDropdownOption);
        for(WebElement element: rentalPeriodOptions){
            if (element.getText().equals(rentalPeriod)){
               element.click();
               break;
            }
        }
    }
    public void selectCheckbox(String color){
        List<WebElement> checkboxColorOptions = driver.findElements(colorField);
        for(WebElement element: checkboxColorOptions){
        if(element.getText().equals(color)){
            element.click();
            break;
    }

}
    }

    public void clickFinalOrderButton(){
        driver.findElement(finallOrderButton).click();
    }
    public void waitModalWindow(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmOrderWindow));
    }

    public void clickYesButtonToConfirmOrder(){
        driver.findElement(yesAnswerOnConfirmOrder).click();
    }

    public void clickToLogo(){
        driver.findElement(logoScooter).click();
    }

    public void waitHomeUrlToBe(){
        wait.until(ExpectedConditions.urlToBe("https://qa-scooter.praktikum-services.ru/"));
    }
    public void clickToYandexLogo(){
        driver.findElement(logoYandex).click();
    }

    public void waitYandexUrlToBe() {
      wait.until(driver -> driver.getWindowHandles().size() > 1);
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            driver.switchTo().window(handle);
            if (driver.getCurrentUrl().contains("dzen")) {
                return;
            }
        }

    }



    public void checkOrderStatus(){
        driver.findElement(checkOrderStatusButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(textFieldToTrackOrder));
        driver.findElement(textFieldToTrackOrder).sendKeys("fmvcnekjvekr");
        driver.findElement(goButtonToCHeckOrderStatus).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(notFoundImage));
    }

}
