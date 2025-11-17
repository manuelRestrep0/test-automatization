package org.calidad.udea.tasks.saucedemo;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;
import org.calidad.udea.ui.saucedemo.CheckoutPage;

public class CompletarCheckout {
    public static Performable conDatos() {
        return Task.where("{0} completa el checkout",
                Enter.theValue("Juan").into(CheckoutPage.FIRST_NAME),
                Enter.theValue("Restrepo").into(CheckoutPage.LAST_NAME),
                Enter.theValue("050001").into(CheckoutPage.POSTAL_CODE),
                Click.on(CheckoutPage.CONTINUE_BUTTON)
        );
    }
}
