import factory.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import pages.OrderScooterPage;

public class DownButtonOrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderScooterPage orderScooterPage;
    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/"; //Адрес главной страницы "Яндекс.Самокат"

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        mainPage = new MainPage(driver);
        orderScooterPage = new OrderScooterPage(driver);
        driver.get(SCOOTER_URL);
        mainPage.clickCookieButton();
        driver.manage().window().maximize();  //Расширение экрана
    }

    @Test
    public void testSecondOrderButton() {
        mainPage.scrollToOrderDownButtonAndClick(); //Скролл и клик на нижнюю кнопку Заказать на главной странице
        orderScooterPage.assertOrderDoneTextVisible(); //Проверяется наличие текста Для кого самокат
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}