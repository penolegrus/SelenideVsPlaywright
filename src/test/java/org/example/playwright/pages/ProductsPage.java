package org.example.playwright.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import io.qameta.allure.Step;
import org.example.playwright.component.ProductComponent;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    private final Page page;

    private final Locator title;
    private final Locator sortFilter;
    private final Locator cartButton;
    private final Locator productItems;

    public ProductsPage(Page page) {
        this.page = page;

        this.title = page.locator(".product_label");
        this.productItems = page.locator("//div[@class='inventory_item']");
        this.sortFilter = page.locator(".product_sort_container");
        this.cartButton = page.locator(".shopping_cart_link");
    }

    @Step("Получить все объекты продуктов")
    public List<ProductComponent> getProducts(){
        List<ProductComponent> items = new ArrayList<>();

        productItems.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        for (Locator productItem : productItems.all()) {
            ProductComponent component = new ProductComponent(productItem);
            items.add(component);
        }

        return items;
    }

    @Step("Получить заголовок страницы с Продуктами")
    public Locator getTitle() {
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
        return new CartPage(page);
    }
}
