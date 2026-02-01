package pom;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage {
    private final WebDriver webDriver;

    public ForgotPasswordPage(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    //локаторы
    private final By loginLink = By.xpath("//a[text()='Войти']");

    @Step("Нажать на ссылку 'Войти'")
    public void clickLoginLink() {
        webDriver.findElement(loginLink).click();
    }
}
