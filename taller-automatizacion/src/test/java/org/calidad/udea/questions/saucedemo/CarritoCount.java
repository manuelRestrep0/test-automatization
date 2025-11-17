package org.calidad.udea.questions.saucedemo;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.calidad.udea.ui.saucedemo.InventoryPage;

public class CarritoCount implements Question<Integer> {

    @Override
    public Integer answeredBy(Actor actor) {
        if (InventoryPage.CART_BADGE.resolveFor(actor).isVisible()) {
            return Integer.parseInt(InventoryPage.CART_BADGE.resolveFor(actor).getText());
        }
        return 0;
    }

    public static CarritoCount valor() {
        return new CarritoCount();
    }
}
