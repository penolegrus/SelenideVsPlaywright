package org.example.selenide;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.example.selenide.pages.CartPage;
import org.example.selenide.pages.ProductsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.itemWithText;
import static com.codeborne.selenide.Condition.text;

/**
 * Простой пример автотеста с Selenide и JUnit 5
 * Демонстрирует основные возможности Selenide с использованием PageComponents
 */
@Epic("Веб-тестирование")
@Feature("Товары")
@DisplayName("Тесты с Selenide")
public class ProductsSelenideTest extends BaseSelenideTest{

    @Test
    public void sortItemsTest() {
        ProductsPage productsPage = loginPage.loginAs("standard_user", "secret_sauce");

        productsPage.getProducts().getFirst().getName().shouldHave(text("Sauce Labs Backpack"));

        productsPage.setSortFilter("Name (Z to A)");

        productsPage.getProducts().getFirst().getName().shouldHave(text("Test.allTheThings() T-Shirt (Red)"));
    }

    @Test
    public void addItemToCartAndBuyTest() {
        ProductsPage productsPage = loginPage.loginAs("standard_user", "secret_sauce");

        String firstItemName = productsPage.getProducts().getFirst().getName().getText();
        productsPage.getProducts().getFirst().addToCart();

        CartPage cartPage = productsPage.clickOnCart();
        cartPage.getItems().shouldHave(itemWithText(firstItemName));

        String firstName = "Oleg";
        String lastName = "Pendrak";
        String zip = "8005553535";

        cartPage.clickOnCheckout()
                .fillInfo(firstName,lastName,zip)
                .clickOnContinue()
                .clickOnFinish();

        cartPage.getCompleteHeader().shouldHave(text("THANK YOU FOR YOUR ORDER"));
    }
}
