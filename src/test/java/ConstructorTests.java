import extension.BrowserExtension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import pom.MainPage;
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
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertEquals("Соусы",objHomePage.findElementBelowBuns());
        assertEquals("Соусы",objHomePage.findSelectedElement());
    }
    @Test
    @DisplayName("успешный переход на Булки")
    public void successLinksToBun() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());

        objHomePage.open();
        objHomePage.findElementBelowBuns();
        assertEquals("Булки",objHomePage.findElementBelowBuns());
        objHomePage.clickSauceLink();
        objHomePage.clickBunLink();
        objHomePage.findSelectedElement();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        assertEquals("Булки",objHomePage.findElementBelowBuns());
        assertEquals("Булки",objHomePage.findSelectedElement());

    }
    @Test
    @DisplayName("успешный переход на Начинки")
    public void successLinksToFillings() {
        MainPage objHomePage = new MainPage(browserExtension.getWebDriver());

        objHomePage.open();
        objHomePage.findElementBelowBuns();
        objHomePage.clickFillingsLink();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        assertEquals("Начинки",objHomePage.findElementBelowBuns());
        assertEquals("Начинки",objHomePage.findSelectedElement());
        System.out.println(objHomePage.findSelectedElement());
    }
}
