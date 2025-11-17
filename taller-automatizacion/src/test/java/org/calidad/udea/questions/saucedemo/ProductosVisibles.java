package org.calidad.udea.questions.saucedemo;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.calidad.udea.ui.saucedemo.CartPage;

public class ProductosVisibles implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return CartPage.PRODUCT_NAME("Sauce Labs Backpack").resolveFor(actor).isVisible()
                && CartPage.PRODUCT_NAME("Sauce Labs Bike Light").resolveFor(actor).isVisible();
    }

    public static ProductosVisibles enCarrito() {
        return new ProductosVisibles();
    }
}
