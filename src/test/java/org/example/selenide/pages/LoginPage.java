package org.example.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    private final SelenideElement usernameField = $("#user-name");
    private final SelenideElement passwordField = $("#password");
    private final SelenideElement loginButton = $("#login-button");
    private final SelenideElement errorMessage = $("h3");

    @Step("Ввести '{username}' в поле для ввода логина")
    public LoginPage typeUsername(String username) {
        usernameField.setValue(username);
        return this;
    }

    @Step("Ввести '{password}' в поле для ввода пароля")
    public LoginPage typePassword(String password) {
        passwordField.setValue(password);
        return this;
    }

    @Step("Получить сообщение об ошибке")
    public SelenideElement getErrorMessage() {
        return errorMessage;
    }

    @Step("Кликнуть на кнопке Войти")
    public ProductsPage submitLogin() {
        loginButton.click();
        return new ProductsPage();
    }

    @Step("Авторизоваться под пользователем с логином '{username}'")
    public ProductsPage loginAs(String username, String password) {
        typeUsername(username);
        typePassword(password);
        return submitLogin();
    }
}
