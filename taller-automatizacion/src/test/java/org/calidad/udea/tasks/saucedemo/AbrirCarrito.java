package org.calidad.udea.tasks.saucedemo;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.calidad.udea.ui.saucedemo.InventoryPage;

public class AbrirCarrito {

    public static Performable ahora() {
        return Task.where("{0} abre el carrito",
                Click.on(InventoryPage.CART_ICON)
        );
    }
}
