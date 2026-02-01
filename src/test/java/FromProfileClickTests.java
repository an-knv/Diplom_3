import extension.BrowserExtension;
import generator.UserExample;
import io.restassured.response.Response;
import model.UserRegister;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import pom.LoginPage;
import pom.MainPage;
import pom.ProfilePage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FromProfileClickTests {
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
    @DisplayName("переход по клику на «Конструктор»")
    public void clickFromProfileConstructorTest() {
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
        objHomePage
                .clickAccountButtonHeader();
        ProfilePage objLK = new ProfilePage(browserExtension.getWebDriver());
        objLK.clickConstr();
        assertTrue(objHomePage.isBottonOrderCreateExist());
        objHomePage.getUrl();
        System.out.println(objHomePage.getUrl());
        assertEquals(objHomePage.getUrl(), MainPage.url);

    }

    @Test
    @DisplayName("переход по клику на логотип")
    public void clickFromProfileLogoTest() {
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
        objHomePage
                .clickAccountButtonHeader();
        ProfilePage objLK = new ProfilePage(browserExtension.getWebDriver());
        objLK.clickLogo();
        assertTrue(objHomePage.isBottonOrderCreateExist());
        objHomePage.getUrl();
        System.out.println(objHomePage.getUrl());
        assertEquals(objHomePage.getUrl(), MainPage.url);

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
