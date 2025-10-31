import factory.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ListQuestionsParametrizedTest {

    private WebDriver driver;
    private MainPage mainPage;
    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/";

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        mainPage = new MainPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(SCOOTER_URL);
        driver.manage().window().maximize();
        mainPage.clickCookieButton();
        mainPage.scrollToBlockButtons();
    }

    private String getExpectedTextByIndex(int index) {
        switch (index) {
            case 0: return mainPage.getCostText();
            case 1: return mainPage.getSeveralScootersText();
            case 2: return mainPage.getTimeCalculatedText();
            case 3: return mainPage.getOrderScooterTodayText();
            case 4: return mainPage.getExtendOrderText();
            case 5: return mainPage.getBringChargerText();
            case 6: return mainPage.getCancelOrderText();
            case 7: return mainPage.getLiveOutsideText();
            default: return "";
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7})
    public void testAccordionDropdown(int index) {

        mainPage.clickClosedDropdownByIndex(index);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainPage.getTextInputLocatorByIndex(index)));

        String actual = mainPage.getTextFromTextInputByIndex(index);
        String expected = getExpectedTextByIndex(index);
        assertEquals(expected, actual);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}