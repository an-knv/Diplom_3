package pom;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class MainPage {
    private final WebDriver webDriver;

    public MainPage(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public static String url = "https://stellarburgers.education-services.ru/";


    // Локатор кнопки личный кабинет
    private final By accountButtonHeader = By.xpath(".//p[text()='Личный Кабинет']");
    // Локатор кнопки Войти в аккаунт
    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    // Локатор кнопки Оформить заказ
    private final By orderCreateButton = By.xpath("//button[text()='Оформить заказ']");
    //локатор в конструкторы Булки
    private final By bun = By.xpath("//div/span[text()='Булки']");
    //Локатор в конструкторе Соусы
    private final By sauce = By.xpath("//div/span[text()='Соусы']");
    //Локатор в конструкторе Начинки
    private final By fillings = By.xpath("//div/span[text()='Начинки']");
    //локатор текста в конструкторе под булками
    private final By text = By.cssSelector(".text.text_type_main-medium.mb-6.mt-10");
    private final By selectedElement = By.cssSelector(".tab_tab_type_current__2BEPc");


    // открыть главную страницу
    public MainPage open() {
        webDriver.get(url);
        return this;
    }

    @Step("Нажать на кнопку 'Личный кабинет' в шапке")
    public MainPage clickAccountButtonHeader() {
        webDriver.findElement(accountButtonHeader).click();
        return new MainPage(webDriver);
    }

    @Step("Нажать на кнопку 'Войти в аккаунт'")
    public MainPage clickLoginButton() {
        webDriver.findElement(loginButton).click();
        return new MainPage(webDriver);
    }

    @Step("проверяем урл страницы")
    public String getUrl() {
        String url = webDriver.getCurrentUrl();
        return url;
    }

    @Step("проверяем наличие кнопки оформить заказ")
    public Boolean isBottonOrderCreateExist() {
        try {
            webDriver.findElement(orderCreateButton);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    @Step("Выбрать булки в Конструкторе")
    public MainPage clickBunLink() {
        webDriver.findElement(bun).click();
        return new MainPage(webDriver);
    }

    @Step("Выбрать соусы в Конструкторе")
    public MainPage clickSauceLink() {
        webDriver.findElement(sauce).click();
        return new MainPage(webDriver);
    }

    @Step("Выбрать соусы в Конструкторе")
    public MainPage clickFillingsLink() {
        webDriver.findElement(fillings).click();
        return new MainPage(webDriver);
    }

    @Step("Найти текст ниже 'Булок'")
    public String findElementBelowBuns() {
        WebElement belowElement = webDriver.findElement(
                with(text).below(webDriver.findElement(bun))
        );
        return belowElement.getText();
    }

    @Step("Найти выделенный текст'")
    public String findSelectedElement() {
        WebElement element = webDriver.findElement(selectedElement);
        return element.getText();
    }
}


