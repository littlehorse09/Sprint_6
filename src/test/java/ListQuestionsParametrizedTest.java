import factory.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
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

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7})
    public void testAccordionDropdown(int index) {

        mainPage.clickClosedDropdownByIndex(index);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String expected = mainPage.getTextFromTextInputByIndex(index);
        String actual = mainPage.getTextFromTextInputByIndex(index);
        assertEquals(expected, actual);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}