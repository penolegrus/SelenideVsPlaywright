package org.example.selenide.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.example.selenide.component.ProductComponent;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Selenide.*;

public class ProductsPage {

    // Локаторы как поля класса
    private final SelenideElement title = $(".product_label");
    private final SelenideElement sortFilter = $(".product_sort_container");
    private final SelenideElement cartButton = $(".shopping_cart_link");

    private final ElementsCollection productItems = $$x("//div[@class='inventory_item']");

    @Step("Получить все объекты продуктов")
    public List<ProductComponent> getProducts(){
        List<ProductComponent> items = new ArrayList<>();

        for (SelenideElement productItem : productItems) {
            ProductComponent component = new ProductComponent(productItem);
            items.add(component);
        }

        return items;
    }

    @Step("Получить заголовок страницы с Продуктами")
    public SelenideElement getTitle() {
        return title;
    }

    @Step("Установить значение <sortName> в 'Фильтр сортировки'")
    public ProductsPage setSortFilter(String sortName) {
        sortFilter.selectOption(sortName);
        return this;
    }

    @Step("Нажать на кнопку Корзина")
    public CartPage clickOnCart() {
        cartButton.click();
        return new CartPage();
    }
}
