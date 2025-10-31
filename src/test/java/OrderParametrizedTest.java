import factory.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.openqa.selenium.WebDriver;
import pages.AboutPage;
import pages.MainPage;
import pages.OrderScooterPage;
import java.util.stream.Stream;

public class OrderParametrizedTest {

    private WebDriver driver;
    private MainPage mainPage;
    private OrderScooterPage orderScooterPage;
    private AboutPage aboutPage;

    public static final String SCOOTER_URL = "https://qa-scooter.praktikum-services.ru/";

    public static Stream<Arguments> getOrderData() {
        return Stream.of(
                Arguments.of("Олеся", "Саломатова", "Ярославль, Жукова, 25", "79809990099", "31.10.2025", "Прокатимся!"),
                Arguments.of("Алексей", "Смирнов", "Москва, Жужа, 1", "79998887766", "10.11.2026", "Подъезд 3"),
                Arguments.of("Кира", "Шеина", "Чарлстон", "19991234567", "11.11.2025", "Вход со двора в арку")
        );
    }

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        mainPage = new MainPage(driver);
        orderScooterPage = new OrderScooterPage(driver);
        aboutPage = new AboutPage(driver);
        driver.get(SCOOTER_URL);
        mainPage.clickCookieButton();
        driver.manage().window().maximize();
    }

    @ParameterizedTest
    @MethodSource("getOrderData")
    public void testFullOrderByFirstButton(String firstName, String lastName, String address, String phoneNumber, String deliveryDate, String comment) {
        mainPage.clickOrderUpButton();

        orderScooterPage.setOrder(firstName, lastName, address, phoneNumber);
        orderScooterPage.nextButtonClick();

        aboutPage.fillOrderForm2(deliveryDate, comment);
        aboutPage.clickPlaceOrderButton();
        aboutPage.clickYesButton();

        assertTrue(aboutPage.isCheckStatusButtonVisible(), "Кнопка 'Посмотреть статус' не отображается");
        assertTrue(aboutPage.isOrderDoneTextVisible(), "Текст 'Заказ оформлен' не отображается");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}