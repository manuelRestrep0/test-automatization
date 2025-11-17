package org.calidad.udea.ui.saucedemo;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class InventoryPage {

    public static final Target ITEM_NAME(String name) {
        return Target.the("product name").located(By.xpath("//div[text()='" + name + "']"));
    }

    public static final Target ADD_BUTTON(String name) {
        return Target.the("add button").located(By.xpath("//div[text()='" + name +
                "']/ancestor::div[@class='inventory_item']//button"));
    }

    public static final Target ITEM_PRICE(String name) {
        return Target.the("product price").located(By.xpath("//div[text()='" + name +
                "']/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']"));
    }

    public static final Target CART_BADGE =
            Target.the("cart badge").located(By.className("shopping_cart_badge"));

    public static final Target CART_ICON =
            Target.the("cart icon").located(By.id("shopping_cart_container"));
}
