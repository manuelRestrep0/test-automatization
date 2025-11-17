package org.calidad.udea.questions.saucedemo;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.calidad.udea.ui.saucedemo.OverviewPage;
import org.calidad.udea.utils.saucedemo.CompraContext;

public class SubtotalCorrecto implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        // precios del inventario guardados antes
        double p1 = CompraContext.precio1;
        double p2 = CompraContext.precio2;

        double subtotalEsperado = p1 + p2;

        double subtotalPagina = Double.parseDouble(
                OverviewPage.SUBTOTAL.resolveFor(actor)
                        .getText()
                        .replace("Item total: $", "")
        );

        return Math.abs(subtotalEsperado - subtotalPagina) < 0.01;
    }

    public static SubtotalCorrecto esCorrecto() {
        return new SubtotalCorrecto();
    }
}
