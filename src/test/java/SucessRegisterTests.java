import extension.BrowserExtension;
import generator.UserExample;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pom.LoginPage;
import pom.MainPage;
import pom.RegisterPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SucessRegisterTests {

    private MainPage mainPage;
    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();


    @Test
    @DisplayName("успешная регистрация пользователя из хедера")
    public void successRegisterHeaderTest() {
        UserExample newUser = UserExample.randomUser();
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());
        LoginPage objLoginPage = new LoginPage(browserExtension.getWebDriver());
        RegisterPage objRegisterPage = new RegisterPage(browserExtension.getWebDriver());
        objHomePage.open()
                .clickAccountButtonHeader();
        objLoginPage.clickRegisterLink();
        objRegisterPage.enterRegisterFields(newUser)
                .clickRegisterButton();
        WebDriverWait wait = new WebDriverWait(browserExtension.getWebDriver(), Duration.ofSeconds(1));
        wait.until(ExpectedConditions.urlToBe(LoginPage.LOGIN_URL));
        objLoginPage.enterAuthFields(newUser)
                .clickEnterButton();
        assertTrue(objHomePage.isBottonOrderCreateExist());

    }

    @Test
    @DisplayName("успешная регистрация пользователя по кнопку войти в аккаунт")
    public void successRegisterAccountTest() {
        UserExample newUser = UserExample.randomUser();
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());
        LoginPage objLoginPage = new LoginPage(browserExtension.getWebDriver());
        RegisterPage objRegisterPage = new RegisterPage(browserExtension.getWebDriver());
        objHomePage.open()
                .clickLoginButton();
        objLoginPage.clickRegisterLink();
        objRegisterPage.enterRegisterFields(newUser)
                .clickRegisterButton();
        WebDriverWait wait = new WebDriverWait(browserExtension.getWebDriver(), Duration.ofSeconds(1));
        wait.until(ExpectedConditions.urlToBe(LoginPage.LOGIN_URL));
        objLoginPage.enterAuthFields(newUser)
                .clickEnterButton();
        assertTrue(objHomePage.isBottonOrderCreateExist());
        objHomePage.getUrl();
        System.out.println(objHomePage.getUrl());
        assertEquals(objHomePage.getUrl(), MainPage.url);
    }

    @Test
    @DisplayName("Ошибку для некорректного пароля. Минимальный пароль — шесть символов.")
    public void registerWrongPasswordTest() {
        UserExample newUser = UserExample.userWrongPassword();
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());
        LoginPage objLoginPage = new LoginPage(browserExtension.getWebDriver());
        RegisterPage objRegisterPage = new RegisterPage(browserExtension.getWebDriver());
        objHomePage.open()
                .clickLoginButton();
        objLoginPage.clickRegisterLink();
        objRegisterPage.enterRegisterFields(newUser)
                .clickRegisterButton();
        assertTrue(objRegisterPage.isWrongPasswordMessageExsist());
    }
}
