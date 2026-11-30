package ru.netology.qa.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.qa.data.DatabaseHelper;
import ru.netology.qa.pages.MainPage;
import ru.netology.qa.pages.PaymentPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.netology.qa.data.DatabaseHelper.getLastCreditStatus;
import static ru.netology.qa.data.DatabaseHelper.getLastPaymentStatus;

public class BuyTourTest {

    MainPage mainPage = new MainPage();
    PaymentPage paymentPage = new PaymentPage();

    @BeforeEach
    void setUp() {
        Configuration.timeout = 20000;
        DatabaseHelper.clearTables();
        mainPage.openPage();
    }

    private void waitForStatus(String expectedStatus, boolean isCredit) throws InterruptedException {
        String actualStatus = null;
        for (int i = 0; i < 20; i++) {
            if (isCredit) {
                actualStatus = getLastCreditStatus();
            } else {
                actualStatus = getLastPaymentStatus();
            }
            if (expectedStatus.equals(actualStatus)) {
                return;
            }
            Thread.sleep(500);
        }
        assertEquals(expectedStatus, actualStatus, "Статус в БД не совпал за 10 секунд");
    }

    // --- ТЕСТЫ ДЛЯ ОБЫЧНОЙ ОПЛАТЫ ---

    @Test
    void shouldBuyTourWithApprovedCard() throws InterruptedException {
        mainPage.clickBuy();
        paymentPage.fillForm("1111 2222 3333 4444", "12", "26", "IVAN IVANOV", "123");

        // Строгая проверка: если баг воспроизведется, тест упадет (Issue #3)
        $(".notification__content").shouldBe(visible).shouldHave(text("Операция одобрена Банком"));

        waitForStatus("APPROVED", false);
    }

    @Test
    void shouldNotBuyTourWithDeclinedCard() throws InterruptedException {
        mainPage.clickBuy();
        paymentPage.fillForm("5555 6666 7777 8888", "12", "26", "IVAN IVANOV", "123");

        // Строгая проверка: если баг воспроизведется, тест упадет (Issue #1)
        $(".notification__content").shouldBe(visible).shouldHave(text("Ошибка! Банк отказал в проведении операции."));

        waitForStatus("DECLINED", false);
    }

    // --- ТЕСТЫ ДЛЯ КРЕДИТА ---

    @Test
    void shouldBuyTourOnCreditWithApprovedCard() throws InterruptedException {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "12", "26", "IVAN IVANOV", "123");

        // Строгая проверка: если баг воспроизведется, тест упадет (Issue #3)
        $(".notification__content").shouldBe(visible).shouldHave(text("Операция одобрена Банком"));

        waitForStatus("APPROVED", true);
    }

    @Test
    void shouldNotBuyTourOnCreditWithDeclinedCard() throws InterruptedException {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("5555 6666 7777 8888", "12", "26", "IVAN IVANOV", "123");

        // Строгая проверка: если баг воспроизведется, тест упадет (Issue #2)
        $(".notification__content").shouldBe(visible).shouldHave(text("Ошибка! Банк отказал в проведении операции."));

        waitForStatus("DECLINED", true);
    }
}