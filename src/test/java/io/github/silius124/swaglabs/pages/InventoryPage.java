package io.github.silius124.swaglabs.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class InventoryPage {
    private final SelenideElement inventoryItem = $(".inventory_item");

    public SelenideElement getInventoryItem(){
        return inventoryItem;
    }
}
