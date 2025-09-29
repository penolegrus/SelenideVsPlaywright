package org.example.selenide.component;

import com.codeborne.selenide.SelenideElement;

public class ProductComponent{

    private final SelenideElement root;

    public ProductComponent(SelenideElement root){
        this.root = root;
    }

    public SelenideElement getName(){
        return root.find(".inventory_item_name");
    }

    public SelenideElement getPrice(){
        return root.find(".inventory_item_price");
    }

    public SelenideElement getDescription(){
        return root.find(".inventory_item_desc");
    }

    public void addToCart(){
        root.$x(".//button").click();
    }
}
