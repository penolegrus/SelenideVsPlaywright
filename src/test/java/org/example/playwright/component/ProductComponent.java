package org.example.playwright.component;

import com.microsoft.playwright.Locator;

public class ProductComponent{

    private final Locator root;

    public ProductComponent(Locator root){
        this.root = root;
    }

    public Locator getName(){
        return root.locator(".inventory_item_name");
    }

    public Locator getPrice(){
        return root.locator(".inventory_item_price");
    }

    public Locator getDescription(){
        return root.locator(".inventory_item_desc");
    }

    public void addToCart(){
        root.locator("xpath=.//button").click();
    }
}
