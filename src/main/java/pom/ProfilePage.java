package pom;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage {
    private final WebDriver webDriver;

    public ProfilePage(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public static String PROFILE_URL = "https://stellarburgers.education-services.ru/account/profile";
    //локаторы
    private final By profileLink = By.xpath("//a[contains(@class, 'Account_link_active__2opc9') and text()='Профиль']");
    private final By buttonExit = By.xpath("//button[(text()='Выход')]");
    private final By info = By.xpath("//p[text()='В этом разделе вы можете изменить свои персональные данные']");
    private final By konstr = By.xpath("//p[contains(@class, 'AppHeader_header__linkText__3q_va') and text()='Конструктор']");
    private final By logo = By.xpath("//div[@class='AppHeader_header__logo__2D0X2']");

    @Step("Ищем ссылку Профиль'")
    public Boolean isLinkProfileExsist() {
        try {
            webDriver.findElement(profileLink);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    @Step("Ищем кнопку Выход'")
    public Boolean isButtonExitExsist() {
        try {
            webDriver.findElement(buttonExit);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    @Step("Ищем информацию о разделе'")
    public Boolean isInfoExsist() {
        try {
            webDriver.findElement(info);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    @Step("Нажать на Конструктор")
    public void clickConstr() {
        webDriver.findElement(konstr).click();
    }

    @Step("Нажать на Логотип")
    public void clickLogo() {
        webDriver.findElement(logo).click();
    }

    @Step("Нажать на Выход")
    public void clickExit() {
        webDriver.findElement(buttonExit).click();
    }
}
