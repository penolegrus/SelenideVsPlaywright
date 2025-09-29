package org.example.playwright;

import io.qameta.allure.*;
import org.example.playwright.pages.ProductsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Простой пример автотеста с Playwright и JUnit 5
 * Демонстрирует основные возможности Playwright для поиска и навигации
 */
@Epic("Веб-тестирование")
@Feature("Авторизация")
@DisplayName("Тесты с Playwright")
public class AuthPlaywrightTest extends BasePlaywrightTest {

    @Test
    public void correctLoginCredentialsTest() {
        ProductsPage productsPage = loginPage.loginAs("standard_user", "secret_sauce");
        assertThat(productsPage.getTitle()).hasText("Products");
    }

    @Test
    public void wrongCredentialsTest() {
        loginPage.loginAs("wrong", "fake");
        assertThat(loginPage.getErrorMessage())
                .hasText("Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void failedTestToWatchTraceTest() {
        ProductsPage productsPage = loginPage.loginAs("standard_user", "secret_sauce");
        assertThat(productsPage.getTitle()).hasText("123123123");
    }
}
