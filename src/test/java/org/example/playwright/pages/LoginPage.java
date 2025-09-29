package org.example.playwright.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class LoginPage {

    private final Page page;

    private final Locator usernameField;
    private final Locator passwordField;
    private final Locator loginButton;
    private final Locator errorMessage;

    public LoginPage(Page page) {
        this.page = page;
        this.usernameField = page.locator("#user-name");
        this.passwordField = page.locator("#password");
        this.loginButton = page.locator("#login-button");
        this.errorMessage = page.locator("h3");
    }

    @Step("Ввести '{username}' в поле для ввода логина")
    public LoginPage typeUsername(final String username) {
        usernameField.fill(username);
        return this;
    }

    @Step("Ввести '{password}' в поле для ввода пароля")
    public LoginPage typePassword(final String password) {
        passwordField.fill(password);
        return this;
    }

    @Step("Получить сообщение об ошибке")
    public Locator getErrorMessage() {
        return errorMessage;
    }

    @Step("Кликнуть на кнопке Войти")
    public ProductsPage submitLogin() {
        loginButton.click();
        return new ProductsPage(page);
    }

    @Step("Авторизоваться под пользователем с логином '{username}'")
    public ProductsPage loginAs(final String username, final String password) {
        typeUsername(username);
        typePassword(password);
        return submitLogin();
    }
}
