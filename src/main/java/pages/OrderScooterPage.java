package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class OrderScooterPage {
    private WebDriver driver;

    public OrderScooterPage(WebDriver driver) {
        this.driver = driver;
    }

    //Форма Для кого самокат
    private By firstNameField = By.xpath("//input[@placeholder='* Имя']"); //Поле Имя
    private By lastNameField = By.xpath("//input[@placeholder='* Фамилия']"); //Поле Фамилия
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']"); //Поле Адрес: куда привезти заказ
    private By metroStationField = By.xpath("//input[@placeholder='* Станция метро']"); //Поле Станция метро
    private By phoneNumberField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']"); //Поле Телефон
    private By nextButton = By.xpath(
            "//button[contains(@class, 'Button_Button__ra12g') and contains(text(), 'Далее')]"); //Кнопка Далее
    private By metroStation = (By.xpath(".//*[text() = 'Черкизовская']"));  //Выбор станции


    //Методы заполнения данными полей Имя, Фамилия, Адрес, Станция метро и Телефон
    public void setFirstName(String firstName) {
        driver.findElement(firstNameField).sendKeys(firstName);
    }
    public void setLastName(String lastName) {
        driver.findElement(lastNameField).sendKeys(lastName);
    }
    public void setDeliveryAddress(String address) {
        driver.findElement(addressField).sendKeys(address);
    }
    public void  setMetro() {
        driver.findElement(metroStationField).click();
        driver.findElement(metroStation).click();
    }
    public void setPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
    }
    public void nextButtonClick() {
        driver.findElement(nextButton).click();
    }

    //Заполнение всех полей заказа (шаг)
    public void setOrder(String firstName, String lastName, String address, String phoneNumber) {
        setFirstName(firstName);
        setLastName(lastName);
        setDeliveryAddress(address);
        setMetro();
        setPhoneNumber(phoneNumber);
    }

    private By forWhomScooterText = By.xpath(".//*[text() = 'Для кого самокат']"); //Локатор заголовка Для кого самокат

    public void assertOrderDoneTextVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(forWhomScooterText));
        if (!element.isDisplayed()) {
            throw new AssertionError("Текст 'Заказ оформлен' не виден");
        }
    }
}