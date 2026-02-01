import extension.BrowserExtension;
import generator.UserExample;
import io.restassured.response.Response;
import model.UserRegister;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.support.ui.WebDriverWait;
import pom.ForgotPasswordPage;
import pom.LoginPage;
import pom.MainPage;
import pom.RegisterPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTests {
    private MainPage mainPage;
    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();


    private steps.UserSteps steps;
    private UserRegister userRegister;
    private String accessToken;
    private Response response;

    @BeforeEach
    public void setUp() {
        steps = new steps.UserSteps();
        UserExample userExample = UserExample.randomUser();
        userRegister = new UserRegister(userExample.getEmail(), userExample.getPassword(), userExample.getName());
        response = steps.registerUser(userRegister);
        steps.printResponseBody(response);
        accessToken = steps.extractAccessTokenFromResponse(response);
    }

    @Test
    @DisplayName("вход по кнопке «Войти в аккаунт» на главной")
    public void enterAccountMainTest() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());
        LoginPage objLoginPage = new LoginPage(browserExtension.getWebDriver());
        objHomePage.open()
                .clickAccountButtonHeader();
        UserExample uiUser = new UserExample(
                userRegister.getEmail(),
                userRegister.getPassword(),
                null);
        objLoginPage.enterAuthFields(uiUser)
                .clickEnterButton();
        assertTrue(objHomePage.isBottonOrderCreateExist());
        objHomePage.getUrl();
        System.out.println(objHomePage.getUrl());
        assertEquals(objHomePage.getUrl(), MainPage.url);

    }

    @Test
    @DisplayName("вход через кнопку «Личный кабинет")
    public void enterButtonPersonalAccountTest() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());
        LoginPage objLoginPage = new LoginPage(browserExtension.getWebDriver());
        objHomePage.open()
                .clickLoginButton();
        UserExample uiUser = new UserExample(
                userRegister.getEmail(),
                userRegister.getPassword(),
                null);
        objLoginPage.enterAuthFields(uiUser)
                .clickEnterButton();
        new WebDriverWait(browserExtension.getWebDriver(), Duration.ofSeconds(3));
        assertTrue(objHomePage.isBottonOrderCreateExist());
        objHomePage.getUrl();
        System.out.println(objHomePage.getUrl());
        assertEquals(objHomePage.getUrl(), MainPage.url);

    }

    @Test
    @DisplayName("вход через кнопку в форме регистрации")
    public void enterRegisterPageTest() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());
        LoginPage objLoginPage = new LoginPage(browserExtension.getWebDriver());
        objHomePage.open()
                .clickLoginButton();
        objLoginPage.clickRegisterLink();
        RegisterPage objRegisterPage = new RegisterPage(browserExtension.getWebDriver());
        objRegisterPage.clickEnterlink();
        UserExample uiUser = new UserExample(
                userRegister.getEmail(),
                userRegister.getPassword(),
                null);
        objLoginPage.enterAuthFields(uiUser)
                .clickEnterButton();
        new WebDriverWait(browserExtension.getWebDriver(), Duration.ofSeconds(3));
        assertTrue(objHomePage.isBottonOrderCreateExist());

    }

    @Test
    @DisplayName("вход через кнопку в форме восстановления пароля")
    public void enterRasswordResetFormTest() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());
        LoginPage objLoginPage = new LoginPage(browserExtension.getWebDriver());
        objHomePage.open()
                .clickLoginButton();
        objLoginPage.clickResetPasswordlink();
        ForgotPasswordPage objForgotPage = new ForgotPasswordPage(browserExtension.getWebDriver());
        objForgotPage.clickLoginLink();
        UserExample uiUser = new UserExample(
                userRegister.getEmail(),
                userRegister.getPassword(),
                null);
        objLoginPage.enterAuthFields(uiUser)
                .clickEnterButton();
        new WebDriverWait(browserExtension.getWebDriver(), Duration.ofSeconds(3));
        assertTrue(objHomePage.isBottonOrderCreateExist());

    }

    @AfterEach
    public void tearDown() {
        if (accessToken != null) {
            try {
                steps.deleteUser(accessToken);
                System.out.println("Пользователь успешно удален");
            } catch (Exception e) {
                System.err.println("Ошибка при удалении пользователя: " + e.getMessage());
            }
        } else {
            System.out.println("AccessToken отсутствует, удаление пропущено");
        }
    }
}
