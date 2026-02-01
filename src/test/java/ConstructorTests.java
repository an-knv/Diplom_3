import extension.BrowserExtension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import pom.MainPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ConstructorTests {

    private MainPage mainPage;
    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();

    @Test
    @DisplayName("успешный переход на Соусы")
    public void successLinksToSauce() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());

        objHomePage.open();
        objHomePage.clickSauceLink();
        objHomePage.findElementBelowBuns();
        WebDriverWait wait = new WebDriverWait(browserExtension.getWebDriver(), Duration.ofSeconds(1));

        wait.until((ExpectedCondition<Boolean>) driver ->
                "Соусы".equals(objHomePage.findSelectedElement())
        );

        assertEquals("Соусы", objHomePage.findElementBelowBuns());
        assertEquals("Соусы", objHomePage.findSelectedElement());
    }

    @Test
    @DisplayName("успешный переход на Булки")
    public void successLinksToBun() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());

        objHomePage.open();
        objHomePage.findElementBelowBuns();
        assertEquals("Булки", objHomePage.findElementBelowBuns());
        objHomePage.clickSauceLink();
        objHomePage.clickBunLink();
        objHomePage.findSelectedElement();
        WebDriverWait wait = new WebDriverWait(browserExtension.getWebDriver(), Duration.ofSeconds(1));
        wait.until((ExpectedCondition<Boolean>) driver ->
                "Булки".equals(objHomePage.findSelectedElement())
        );
        assertEquals("Булки", objHomePage.findElementBelowBuns());
        assertEquals("Булки", objHomePage.findSelectedElement());

    }

    @Test
    @DisplayName("успешный переход на Начинки")
    public void successLinksToFillings() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());

        objHomePage.open();
        objHomePage.findElementBelowBuns();
        objHomePage.clickFillingsLink();
        WebDriverWait wait = new WebDriverWait(browserExtension.getWebDriver(), Duration.ofMillis(1));
        wait.until((ExpectedCondition<Boolean>) driver ->
                "Начинки".equals(objHomePage.findElementBelowBuns())
        );
        assertEquals("Начинки", objHomePage.findElementBelowBuns());
        assertEquals("Начинки", objHomePage.findSelectedElement());
        System.out.println(objHomePage.findSelectedElement());
    }
}
