package org.calidad.udea.questions.saucedemo;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.calidad.udea.ui.saucedemo.OverviewPage;

public class PaginaOverviewVisible implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return OverviewPage.SUBTOTAL.resolveFor(actor).isVisible();
    }

    public static PaginaOverviewVisible esVisible() {
        return new PaginaOverviewVisible();
    }
}
