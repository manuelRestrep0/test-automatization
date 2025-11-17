package org.calidad.udea.questions.saucedemo;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.calidad.udea.ui.saucedemo.OverviewPage;

public class TotalCorrecto implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        double subtotal = Double.parseDouble(
                OverviewPage.SUBTOTAL.resolveFor(actor).getText()
                        .replace("Item total: $", "")
        );

        double tax = Double.parseDouble(
                OverviewPage.TAX.resolveFor(actor).getText()
                        .replace("Tax: $", "")
        );

        double totalCalculado = subtotal + tax;

        double totalPagina = Double.parseDouble(
                OverviewPage.TOTAL.resolveFor(actor).getText()
                        .replace("Total: $", "")
        );

        return Math.abs(totalCalculado - totalPagina) < 0.01;
    }

    public static TotalCorrecto esCorrecto() {
        return new TotalCorrecto();
    }
}
