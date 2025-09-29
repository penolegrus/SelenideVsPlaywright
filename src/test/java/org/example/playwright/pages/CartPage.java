package org.example.playwright.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class CartPage {

    // Локаторы как поля класса (все в CSS формате)
    private final Locator items;
    private final Locator checkoutButton;
    private final Locator firstNameField;
    private final Locator lastNameField;
    private final Locator postalCodeField;
    private final Locator continueButton;
    private final Locator finishButton;
    private final Locator completeHeader;

    public CartPage(Page page) {
        // Инициализируем локаторы в конструкторе (XPath заменены на CSS)
        this.items = page.locator(".inventory_item_name");
        this.checkoutButton = page.locator("a[class='btn_action checkout_button']");
        this.firstNameField = page.locator("[data-test='firstName']");
        this.lastNameField = page.locator("[data-test='lastName']");
        this.postalCodeField = page.locator("[data-test='postalCode']");
        this.continueButton = page.locator("input[class='btn_primary cart_button']");
        this.finishButton = page.locator("a[class='btn_action cart_button']");
        this.completeHeader = page.locator("h2");
    }

    @Step("Получить все названия товаров в корзине")
    public Locator getItems() {
        return items;
    }

    @Step("Кликнуть по копке Checkout")
    public CartPage clickOnCheckout() {
        checkoutButton.click();
        return this;
    }

    @Step("Заполнить информации о доставке <firstName>, <lastName>, <postalCode>\"")
    public CartPage fillInfo(String firstName, String lastName, String postalCode) {
        firstNameField.fill(firstName);
        lastNameField.fill(lastName);
        postalCodeField.fill(postalCode);
        return this;
    }

    @Step("Кликнуть по кнопке Продолжить")
    public CartPage clickOnContinue() {
        continueButton.click();
        return this;
    }

    @Step("Клик по кнопке Финиш")
    public CartPage clickOnFinish() {
        finishButton.click();
        return this;
    }

    @Step("Получить заголовок о завершении покупки")
    public Locator getCompleteHeader() {
        return completeHeader;
    }
}
