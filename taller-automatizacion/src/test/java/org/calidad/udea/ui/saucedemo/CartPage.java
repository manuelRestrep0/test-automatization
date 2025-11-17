package org.calidad.udea.ui.saucedemo;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {

    public static final Target PRODUCT_NAME(String name) {
        return Target.the("cart product name")
                .located(By.xpath("//div[@class='inventory_item_name' and text()='" + name + "']"));
    }

    public static final Target PRODUCT_PRICE(String name) {
        return Target.the("cart product price")
                .located(By.xpath("//div[text()='" + name +
                        "']/following::div[@class='inventory_item_price'][1]"));
    }

    public static final Target CHECKOUT_BUTTON =
            Target.the("checkout button").located(By.id("checkout"));
}
