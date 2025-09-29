package org.example.playwright;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.example.playwright.pages.CartPage;
import org.example.playwright.pages.ProductsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Простой пример автотеста с Playwright и JUnit 5
 * Демонстрирует основные возможности Playwright с использованием PageComponents
 */
@Epic("Веб-тестирование")
@Feature("Товары")
@DisplayName("Тесты с Playwright")
public class ProductsPlaywrightTest extends BasePlaywrightTest {

    @Test
    public void sortItemsTest() {
        ProductsPage productsPage = loginPage.loginAs("standard_user", "secret_sauce");

        assertThat(productsPage.getProducts().getFirst().getName()).hasText("Sauce Labs Backpack");

        productsPage.setSortFilter("Name (Z to A)");

        assertThat(productsPage.getProducts().getFirst().getName()).hasText("Test.allTheThings() T-Shirt (Red)");
    }

    @Test
    public void addItemToCartAndBuyTest() {
        ProductsPage productsPage = loginPage.loginAs("standard_user", "secret_sauce");

        String firstItemName = productsPage.getProducts().getFirst().getName().textContent();
        productsPage.getProducts().getFirst().addToCart();

        CartPage cartPage = productsPage.clickOnCart();
        assertThat(cartPage.getItems()).containsText(firstItemName);

        String firstName = "Oleg";
        String lastName = "Pendrak";
        String zip = "8005553535";

        cartPage.clickOnCheckout()
                .fillInfo(firstName,lastName,zip)
                .clickOnContinue()
                .clickOnFinish();

        assertThat(cartPage.getCompleteHeader()).hasText("THANK YOU FOR YOUR ORDER");
    }
}
