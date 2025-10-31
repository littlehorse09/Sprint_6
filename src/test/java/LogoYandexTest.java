import factory.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import pages.MainPage;

public class LogoYandexTest {

    private WebDriver driver;
    private MainPage mainPage;
    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/";

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        mainPage = new MainPage(driver);
        driver.get(SCOOTER_URL);
        mainPage.clickCookieButton();
        driver.manage().window().maximize();
    }

    @Test
    public void testYandexLogoLinkOpensInNewWindow() {
        mainPage.clickYandexLogo();
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(webDriver -> webDriver.getCurrentUrl().contains("dzen.ru"));
        assertTrue(driver.getCurrentUrl().contains("dzen.ru"), "Не открыт Дзен с логотипа Яндекса");
        driver.close();
        driver.switchTo().window(originalWindow);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}