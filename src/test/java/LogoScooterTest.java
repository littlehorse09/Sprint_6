import factory.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import pages.OrderScooterPage;

//Проверить: если нажать на логотип «Самоката», попадёшь на главную страницу «Самоката».
public class LogoScooterTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderScooterPage orderScooterPage;
    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/"; //Адрес главной страницы "Яндекс Самоката"

    @BeforeEach
    public void setUp() {
        //System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
        //driver = new ChromeDriver(); // Хром
        //System.setProperty("webdriver.gecko.driver", "src/main/resources/geckodriver.exe");
        //driver = new FirefoxDriver(); // Мозилла

        driver = WebDriverFactory.createDriver();
        mainPage = new MainPage(driver);
        orderScooterPage = new OrderScooterPage(driver);
        driver.get(SCOOTER_URL);
        mainPage.clickCookieButton();
        mainPage.clickOrderUpButton();
    }

    @Test
    public void testScooterUrl() {
        mainPage.clickLogoScooter();
        // Проверяем, что текущий URL соответствует ожидаемому URL
        String expectedUrl = "https://qa-scooter.praktikum-services.ru/";
        String actualUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, actualUrl);

    }

    @AfterEach
    public void teardown() {
        driver.quit();
    }

}