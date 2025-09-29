package org.example.playwright;

import com.microsoft.playwright.*;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.example.playwright.pages.LoginPage;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.RegisterExtension;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Базовый класс для всех Playwright тестов с JUnit 5
 * Управляет жизненным циклом браузера и предоставляет общие утилиты
 * Каждый тест запускается в собственном экземпляре браузера
 */
public class BasePlaywrightTest {

    // Статическая переменная только для Playwright
    protected static Playwright playwright;

    // Переменные для каждого теста
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    // Для трейсов чтобы потом данные по упавшему тесту в аллюр добавить
    private String tracePath;

    // Чтобы в тестах не инициализировать авторизацию
    protected LoginPage loginPage;


    /**
     * Настройка выполняется один раз для всех тестов класса
     * Инициализируем только Playwright
     */
    @BeforeAll
    static void setUpAll() {
        // Создаем экземпляр Playwright
        playwright = Playwright.create();

        // Создаем папку с трейсами
        File traceDir = new File("traces");
        if (!traceDir.exists()) {
            traceDir.mkdirs();
        }
    }

    /**
     * Настройка перед каждым тестом
     * Создаем новый браузер, контекст и страницу для каждого теста
     */
    @BeforeEach
    @Step("Инициализация нового теста")
    public void setUp(TestInfo testInfo) {
        // Запускаем новый браузер для каждого теста
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)          // Показывать браузер для наглядности
                .setSlowMo(1));            // Замедление для демонстрации (500мс между действиями)

        // Создаем новый контекст браузера (изолированная сессия)
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1920, 1080)     // Размер окна браузера
                .setLocale("ru-RU"));            // Локализация для русского интерфейса


        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS"));
        String testName = testInfo.getDisplayName().replaceAll("[^a-zA-Z0-9]", "_");
        tracePath = String.format("traces/trace_%s_%s.zip", testName, timestamp);

        // Начинаем запись трейса перед созданием страницы
        context.tracing().start(new Tracing.StartOptions()
                .setTitle("Test: " + testInfo.getDisplayName())
                .setScreenshots(true)    // Скриншоты для каждого действия
                .setSnapshots(true)      // DOM снапшоты
                .setSources(true));      // Исходный код

        // Создаем новую страницу
        page = context.newPage();

        // Настраиваем таймауты
        page.setDefaultTimeout(30000);           // 30 секунд на элементы
        page.setDefaultNavigationTimeout(30000); // 30 секунд на навигацию


        // Добавляем консольные сообщения в отчет (полезно для отладки)
        page.onConsoleMessage(msg -> {
            if (msg.type().equals("error")) {
                Allure.addAttachment("Ошибка в консоли браузера", msg.text());
            }
        });

        // Открываем стартовую страницу
        page.navigate("https://www.saucedemo.com/v1/");
        loginPage = new LoginPage(page);
    }

    /**
     * Очистка после каждого теста
     * Закрываем браузер полностью после каждого теста
     */
    @AfterEach
    public void tearDown() {
        // Закрываем страницу
        if (page != null) {
            page.close();
        }

        // Закрываем контекст
        if (context != null) {
            context.close();
        }

        // Закрываем браузер для каждого теста
        if (browser != null) {
            browser.close();
        }
    }

    /**
     * Финальная очистка после всех тестов класса
     * Завершаем только Playwright
     */
    @AfterAll
    static void tearDownAll() {
        // Завершаем работу Playwright
        if (playwright != null) {
            playwright.close();
        }
    }

    @Attachment(value = "Failed Test Case Screenshot", type = "image/png")
    private byte[] captureScreenshotOnFailure() {
        return page.screenshot();
    }

    /**
     * Создает и прикрепляет трейс к Allure отчету
     */
    private void captureAndAttachTrace(String testName) {
        try {
            if (context != null) {
                Path traceFile = Paths.get(tracePath);

                // Останавливаем трейс и сохраняем в файл
                context.tracing().stop(new Tracing.StopOptions().setPath(traceFile));

                // Читаем файл трейса и прикрепляем к Allure отчету
                if (Files.exists(traceFile)) {
                    try (FileInputStream fis = new FileInputStream(traceFile.toFile())) {
                        Allure.addAttachment(
                                "Трейс теста: " + testName,
                                "application/zip",
                                fis,
                                ".zip"
                        );
                    }

                    System.out.println("Трейс сохранен и добавлен в отчет: " + tracePath);

                     Files.deleteIfExists(traceFile);
                } else {
                    System.err.println("Файл трейса не найден: " + tracePath);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении трейса: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @RegisterExtension
    AfterTestExecutionCallback callback =
            context -> {
                Optional<Throwable> exception = context.getExecutionException();
                if (exception.isPresent()) {
                    captureScreenshotOnFailure();
                    // https://trace.playwright.dev/ тут смотреть трейсы
                    captureAndAttachTrace(context.getDisplayName());
                }
            };
}
