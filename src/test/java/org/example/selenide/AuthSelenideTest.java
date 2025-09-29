package org.example.selenide;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.example.selenide.pages.ProductsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;

/**
 * Простой пример автотеста с Selenide и JUnit 5
 * Демонстрирует основные возможности Selenide для поиска и навигации
 */
@Epic("Веб-тестирование")
@Feature("Авторизация")
@DisplayName("Тесты с Selenide")
public class AuthSelenideTest extends BaseSelenideTest{

    @Test
    public void correctLoginCredentialsTest() {
        ProductsPage productsPage = loginPage.loginAs("standard_user", "secret_sauce");
        productsPage.getTitle().shouldHave(text("Products"));
    }

    @Test
    public void wrongCredentialsTest() {
        loginPage.loginAs("wrong", "fake");
        loginPage.getErrorMessage().shouldHave(text("Epic sadface: Username and password do not match any user in this service"));
    }

    @Test
    public void failedToWatchScreenshotsTest() {
        ProductsPage productsPage = loginPage.loginAs("standard_user", "secret_sauce");
        productsPage.getTitle().shouldHave(text("DEMO_FAIL"));
    }
}