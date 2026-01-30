import extension.BrowserExtension;
import generator.UserExample;
import io.restassured.response.Response;
import model.UserRegister;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import pom.LoginPage;
import pom.MainPage;
import pom.ProfilePage;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class LogoutTest {
    private MainPage mainPage;
    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();


    private Steps.UserSteps steps;
    private UserRegister userRegister;
    private String accessToken;
    private Response response;

    @BeforeEach
    public void setUp() {
        steps = new Steps.UserSteps();
        UserExample userExample = UserExample.randomUser();
        userRegister = new UserRegister(userExample.getEmail(), userExample.getPassword(), userExample.getName());
        response = steps.registerUser(userRegister);
        steps.printResponseBody(response);
        accessToken = steps.extractAccessTokenFromResponse(response);
    }

    @Test
    @DisplayName("выход по кнопке «Выйти» в личном кабинете")
    public void exitAccountMainTest() {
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
        objLK.clickExit();
        objLoginPage.isBottonEnterExist();
        assertEquals(objHomePage.getUrl(), LoginPage.LOGIN_URL);

    }
}
