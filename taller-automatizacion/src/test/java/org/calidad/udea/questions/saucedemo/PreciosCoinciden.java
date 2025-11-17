package org.calidad.udea.questions.saucedemo;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.calidad.udea.ui.saucedemo.CartPage;
import org.calidad.udea.utils.saucedemo.CompraContext;

public class PreciosCoinciden implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        double p1Carrito = Double.parseDouble(
                CartPage.PRODUCT_PRICE("Sauce Labs Backpack").resolveFor(actor).getText().replace("$","")
        );

        double p2Carrito = Double.parseDouble(
                CartPage.PRODUCT_PRICE("Sauce Labs Bike Light").resolveFor(actor).getText().replace("$","")
        );

        return Math.abs(CompraContext.precio1 - p1Carrito) < 0.01
                && Math.abs(CompraContext.precio2 - p2Carrito) < 0.01;
    }

    public static PreciosCoinciden correctamente() {
        return new PreciosCoinciden();
    }
}
