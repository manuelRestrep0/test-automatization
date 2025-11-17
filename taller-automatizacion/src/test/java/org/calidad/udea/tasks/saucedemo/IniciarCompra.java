package org.calidad.udea.tasks.saucedemo;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.calidad.udea.ui.saucedemo.CartPage;

public class IniciarCompra {
    public static Performable proceso() {
        return Task.where("{0} inicia el checkout",
                Click.on(CartPage.CHECKOUT_BUTTON)
        );
    }
}
