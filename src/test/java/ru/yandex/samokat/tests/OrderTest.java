package ru.yandex.samokat.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.samokat.pages.MainPage;
import ru.yandex.samokat.pages.OrderPage;
import java.time.Duration;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.open();
        mainPage.acceptCookies();
    }

    private static Stream<Arguments> orderDataProvider() {
        return Stream.of(
                // Первый набор данных с top button
                Arguments.of(
                        "top", // buttonType
                        "Иван", // name
                        "Иванов", // surname
                        "ул. Ленина, 1", // address
                        "Сокольники", // metro
                        "+79991234567", // phone
                        "01.01.2023", // date
                        "сутки", // rentalPeriod
                        "black", // color
                        "Позвонить за час" // comment
                ),
                // Первый набор данных с bottom button
                Arguments.of(
                        "bottom", // buttonType
                        "Иван", // name
                        "Иванов", // surname
                        "ул. Ленина, 1", // address
                        "Сокольники", // metro
                        "+79991234567", // phone
                        "01.01.2023", // date
                        "сутки", // rentalPeriod
                        "black", // color
                        "Позвонить за час" // comment
                ),
                // Второй набор данных с top button
                Arguments.of(
                        "top", // buttonType
                        "Петр", // name
                        "Петров", // surname
                        "ул. Пушкина, 10", // address
                        "Черкизовская", // metro
                        "+79998765432", // phone
                        "02.01.2023", // date
                        "двое суток", // rentalPeriod
                        "grey", // color
                        "Не звонить" // comment
                ),
                // Второй набор данных с bottom button
                Arguments.of(
                        "bottom", // buttonType
                        "Петр", // name
                        "Петров", // surname
                        "ул. Пушкина, 10", // address
                        "Черкизовская", // metro
                        "+79998765432", // phone
                        "02.01.2023", // date
                        "двое суток", // rentalPeriod
                        "grey", // color
                        "Не звонить" // comment
                )
        );
    }

    @ParameterizedTest(name = "Заказ через {0} кнопку: {1} {2}")
    @MethodSource("orderDataProvider")
    public void testOrder(
            String buttonType,
            String name,
            String surname,
            String address,
            String metro,
            String phone,
            String date,
            String rentalPeriod,
            String color,
            String comment
    ) {
        // Нажимаем соответствующую кнопку заказа
        if ("top".equals(buttonType)) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // Заполняем и подтверждаем заказ
        orderPage.fillFirstStep(name, surname, address, metro, phone);
        orderPage.fillSecondStep(date, rentalPeriod, color, comment);

        // Проверяем успешность заказа
        assertTrue(orderPage.isSuccessModalDisplayed(), "Модальное окно успешного заказа не отображается");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}