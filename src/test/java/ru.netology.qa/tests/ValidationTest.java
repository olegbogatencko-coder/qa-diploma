package ru.netology.qa.tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.qa.data.DatabaseHelper;
import ru.netology.qa.pages.MainPage;
import ru.netology.qa.pages.PaymentPage;

import static com.codeborne.selenide.Selenide.$;

public class ValidationTest {

    MainPage mainPage = new MainPage();
    PaymentPage paymentPage = new PaymentPage();

    @BeforeEach
    void setUp() {
        Configuration.timeout = 10000;
        DatabaseHelper.clearTables();
        mainPage.openPage();
    }

    @Test
    void shouldShowErrorIfCardNumberIsEmpty() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("", "12", "26", "IVAN IVANOV", "123");
        $("span.input__sub").shouldHave(Condition.text("Поле обязательно для заполнения"));
    }

    @Test
    void shouldShowErrorIfMonthIsEmpty() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "", "26", "IVAN IVANOV", "123");
        $("span.input__sub").shouldHave(Condition.text("Поле обязательно для заполнения"));
    }

    @Test
    void shouldShowErrorIfYearIsEmpty() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "12", "", "IVAN IVANOV", "123");
        $("span.input__sub").shouldHave(Condition.text("Поле обязательно для заполнения"));
    }

    @Test
    void shouldShowErrorIfOwnerIsEmpty() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "12", "26", "", "123");
        $("span.input__sub").shouldHave(Condition.text("Поле обязательно для заполнения"));
    }

    @Test
    void shouldShowErrorIfCvcIsEmpty() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "12", "26", "IVAN IVANOV", "");
        $("span.input__sub").shouldHave(Condition.text("Поле обязательно для заполнения"));
    }

    @Test
    void shouldShowErrorIfCardNumberIsInvalid() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("abcd", "12", "26", "IVAN IVANOV", "123");
        $("span.input__sub").shouldHave(Condition.text("Неверный формат"));
    }

    @Test
    void shouldShowErrorIfCardIsExpired() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "12", "23", "IVAN IVANOV", "123");
        $("span.input__sub").shouldHave(Condition.text("Истёк срок действия карты"));
    }
    @Test
    void shouldShowErrorIfCvcIsTooShort() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "12", "26", "IVAN IVANOV", "12");
        $("span.input__sub").shouldHave(Condition.text("Неверный формат"));
    }

    @Test
    void shouldShowErrorIfMonthIsInvalid() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "13", "26", "IVAN IVANOV", "123");
        $("span.input__sub").shouldHave(Condition.text("Неверный формат"));
    }

    @Test
    void shouldShowErrorIfOwnerContainsDigits() {
        mainPage.clickBuyInCredit();
        paymentPage.fillForm("1111 2222 3333 4444", "12", "26", "IVAN 123", "123");
        $("span.input__sub").shouldHave(Condition.text("Неверный формат"));
    }
}