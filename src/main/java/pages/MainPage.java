package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

//Класс главной страницы "Яндекс.Самокат"
public class MainPage {
    private WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }
    private static final String MAIN_URL = "https://qa-scooter.praktikum-services.ru/";

    //Верхняя кнопка Заказать
    private By orderUpButton = By.xpath(
            "//button[@class='Button_Button__ra12g' and text()='Заказать']");
    //Нижняя кнопка Заказать
    private By orderDownButton = By.xpath(
            "//button[@class='Button_Button__ra12g Button_UltraBig__UU3Lp' or (@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать')]");

    // Клик на верхнюю кнопку Заказать
    public void clickOrderUpButton() {
        driver.findElement(orderUpButton).click();
    }

    //Скролл и клик на нижнюю кнопку Заказать
    public void scrollToOrderDownButtonAndClick() {
        WebElement element = driver.findElement(orderDownButton);
        // Прокрутка к элементу
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        // Ожидание
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.elementToBeClickable(orderDownButton));
        // Клик по кнопке
        element.click();
    }

    // Клик на нижнюю кнопку Заказать
    public void clickOrderDownButton() {
        driver.findElement(orderDownButton).click();
    }

    //Логотип Самокат
    private By logoScooter = By.xpath("//img[@alt='Scooter']");
    // Клик на логотип Самокат
    public void clickLogoScooter() {
        driver.findElement(logoScooter).click();
    }

    // Кнопка  про куки
    private By cookieButton = By.id("rcc-confirm-button");
    // Клик на кнопку про куки
    public void clickCookieButton() {
        driver.findElement(cookieButton).click();
    }

    //Кнопки списка
    private By costButton = By.id("accordion__heading-0"); // Кнопка первая "Сколько это стоит? И как оплатить"
    private By severalScootersButton = By.id("accordion__heading-1"); // Кнопка вторая "Хочу сразу несколько самокатов! Так можно?"
    private By timeCalculatedButton = By.id("accordion__heading-2"); // Кнопка третья "Как рассчитывается время аренды?"
    private By orderScooterTodayButton = By.id("accordion__heading-3"); // Кнопка четвертая "Можно ли заказать самокат прямо на сегодня?"
    private By extendOrderButton = By.id("accordion__heading-4"); // Кнопка пятая "Можно ли продлить заказ или вернуть самокат раньше?"
    private By bringChargerButton = By.id("accordion__heading-5"); // Кнопка шестая "Вы привозите зарядку вместе с самокатом?"
    private By cancelOrderButton = By.id("accordion__heading-6"); // Кнопка седьмая "Можно ли отменить заказ?"
    private By liveOutsideButton = By.id("accordion__heading-7"); // Кнопка восьмая "Я живу за МКАДом, привезёте?"

    //Тексты при кликах кнопок списка
    private By costText = By.xpath("//p[contains(text(),'Сутки — 400 рублей. Оплата курьеру — наличными или картой.')]");
    private By severalScootersText = By.xpath("//p[contains(text(),'Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.')]");
    private By timeCalculatedText = By.xpath("//p[contains(text(),'Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.')]");
    private By orderScooterTodayText = By.xpath("//p[contains(text(),'Только начиная с завтрашнего дня. Но скоро станем расторопнее.')]");
    private By extendOrderText = By.xpath("//p[contains(text(),'Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.')]");
    private By bringChargerText = By.xpath("//p[contains(text(),'Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.')]");
    private By cancelOrderText = By.xpath("//p[contains(text(),'Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.')]");
    private By liveOutsideText = By.xpath("//p[contains(text(),'Да, обязательно. Всем самокатов! И Москве, и Московской области.')]");

    // Методы кликов по кнопкам
    public void clickCostButton() {
        driver.findElement(costButton).click();
    }
    public void clickSeveralScootersButton() {
        driver.findElement(severalScootersButton).click();
    }
    public void clickTimeCalculatedButton() {
        driver.findElement(timeCalculatedButton).click();
    }
    public void clickOrderScooterTodayButton() {
        driver.findElement(orderScooterTodayButton).click();
    }
    public void clickExtendOrderButton() {
        driver.findElement(extendOrderButton).click();
    }
    public void clickBringChargerButton() {
        driver.findElement(bringChargerButton).click();
    }
    public void clickCancelOrderButton() {
        driver.findElement(cancelOrderButton).click();
    }
    public void clickLiveOutsideButton() {
        driver.findElement(liveOutsideButton).click();
    }

    // Методы появляющегося текста
    public String getCostText() {
        return driver.findElement(costText).getText();
    }
    public String getSeveralScootersText() {
        return driver.findElement(severalScootersText).getText();
    }
    public String getTimeCalculatedText() {
        return driver.findElement(timeCalculatedText).getText();
    }
    public String getOrderScooterTodayText() {
        return driver.findElement(orderScooterTodayText).getText();
    }
    public String getExtendOrderText() {
        return driver.findElement(extendOrderText).getText();
    }
    public String getBringChargerText() {
        return driver.findElement(bringChargerText).getText();
    }
    public String getCancelOrderText() {
        return driver.findElement(cancelOrderText).getText();
    }
    public String getLiveOutsideText() {
        return driver.findElement(liveOutsideText).getText();
    }

    //Форматы локаторов для кнопок и их текстов
    private String closedDropdownLocatorFormat = "accordion__heading-%d";
    private String textInputLocatorFormat = "accordion__panel-%d";


    // Метод клика по закрытому дропдауну с динамическими локаторами
    public void clickClosedDropdownByIndex(int index) {
        //driver.findElement(By.id(String.format(closedDropdownLocatorFormat, index))).click();
        By locator = By.id(String.format(closedDropdownLocatorFormat, index));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    // Метод получения текста из текстового поля с использованием форматирования локатора
    public String getTextFromTextInputByIndex(int index) {
        return  driver.findElement(By.id(String.format(textInputLocatorFormat, index))).getText();
    }

    // Метод скролла до начала блока кнопок и клик на первый элемент (для успеха в Firefox)
    public void scrollToBlockButtons() {
        WebElement element = driver.findElement(By.id("accordion__heading-0"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(element));

        element.click();
    }

    private By yandexLogo = By.xpath("//img[@alt='Yandex']");
    public void clickYandexLogo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(yandexLogo));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", logo);
        logo.click();
    }

    public By getTextInputLocatorByIndex(int index) {
        return By.id(String.format("accordion__panel-%d", index));
    }
}