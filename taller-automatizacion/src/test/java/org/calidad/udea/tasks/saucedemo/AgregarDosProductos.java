package org.calidad.udea.tasks.saucedemo;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.calidad.udea.ui.saucedemo.InventoryPage;
import org.calidad.udea.utils.saucedemo.CompraContext;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarDosProductos {

    static final String PRODUCTO1 = "Sauce Labs Backpack";
    static final String PRODUCTO2 = "Sauce Labs Bike Light";

    public static Performable enInventario() {
        return Task.where("{0} agrega dos productos",
                actor -> {
                    // Tomamos los precios del inventario ANTES de hacer click
                    String p1 = InventoryPage.ITEM_PRICE(PRODUCTO1).resolveFor(actor).getText();
                    String p2 = InventoryPage.ITEM_PRICE(PRODUCTO2).resolveFor(actor).getText();

                    CompraContext.precio1 = Double.parseDouble(p1.replace("$",""));
                    CompraContext.precio2 = Double.parseDouble(p2.replace("$",""));

                    // Ahora si hacer los clicks
                    Click.on(InventoryPage.ADD_BUTTON(PRODUCTO1)).performAs(actor);
                    Click.on(InventoryPage.ADD_BUTTON(PRODUCTO2)).performAs(actor);
                }
        );
    }
}
