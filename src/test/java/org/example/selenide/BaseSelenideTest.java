package org.example.selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.example.selenide.pages.LoginPage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

/**
 * Базовый класс для всех Selenide тестов с JUnit 5
 * Настраивает общие параметры и управляет жизненным циклом браузера
 */
public class BaseSelenideTest {

    protected LoginPage loginPage;

    /**
     * Настройки, выполняемые один раз для всех тестов класса
     * Здесь настраиваем Selenide и подключаем Allure отчеты
     */
    @BeforeAll
    static void setUpAll() {
        // Подключаем Allure listener для красивых отчетов
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)           // Автоматические скриншоты
                        .savePageSource(false));     // Не сохраняем исходный код страницы

        // Основные настройки Selenide
        Configuration.browser = "chrome";           // Выбираем браузер
        Configuration.browserSize = "1920x1080";    // Размер окна браузера
        Configuration.timeout = 10000;              // Таймаут ожидания элементов (10 сек)
        Configuration.pageLoadTimeout = 30000;      // Таймаут загрузки страницы (30 сек)
        Configuration.headless = false;             // Показывать браузер (true = скрытый режим)
        Configuration.screenshots = true;           // Скриншоты при ошибках
        Configuration.savePageSource = true;       // Не сохраняем HTML при ошибках
    }

    /**
     * Действия перед каждым тестом
     * Можно добавить специфические настройки для отдельных тестов
     */
    @BeforeEach
    void setUp() {
        Selenide.open("https://www.saucedemo.com/v1/");
        loginPage = new LoginPage();
    }

    /**
     * Действия после каждого теста
     * Очищаем состояние для следующего теста
     */
    @AfterEach
    void tearDown() {
        // Закрываем все окна браузера
        Selenide.closeWebDriver();
    }

    /**
     * Действия после всех тестов класса
     * Отключаем Allure listener
     */
    @AfterAll
    static void tearDownAll() {
        SelenideLogger.removeListener("AllureSelenide");
    }
}
