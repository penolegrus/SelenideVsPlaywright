package org.example.selenide.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebElementCondition;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CartPage {

    // Локаторы как поля класса
    private final ElementsCollection items = $$(".inventory_item_name");
    private final SelenideElement checkoutButton = $("a.btn_action.checkout_button");
    private final SelenideElement firstNameField = $("[data-test='firstName']");
    private final SelenideElement lastNameField = $("[data-test='lastName']");
    private final SelenideElement postalCodeField = $("[data-test='postalCode']");
    private final SelenideElement continueButton = $("input.btn_primary.cart_button");
    private final SelenideElement finishButton = $("a.btn_action.cart_button");
    private final SelenideElement completeHeader = $("h2");

    @Step("Получить все названия товаров в корзине")
    public ElementsCollection getItems() {
        return items;
    }

    @Step("Кликнуть по копке Checkout")
    public CartPage clickOnCheckout() {
        checkoutButton.click();
        return this;
    }

    @Step("Заполнить информации о доставке <firstName>, <lastName>, <postalCode>")
    public CartPage fillInfo(String firstName, String lastName, String postalCode) {
        firstNameField.setValue(firstName);
        lastNameField.setValue(lastName);
        postalCodeField.setValue(postalCode);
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
    public SelenideElement getCompleteHeader() {
        return completeHeader;
    }
}
