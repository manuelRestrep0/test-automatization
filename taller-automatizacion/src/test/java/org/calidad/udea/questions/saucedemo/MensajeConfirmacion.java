package org.calidad.udea.questions.saucedemo;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.calidad.udea.ui.saucedemo.CompletePage;

public class MensajeConfirmacion implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return CompletePage.MESSAGE.resolveFor(actor).getText();
    }

    public static MensajeConfirmacion texto() {
        return new MensajeConfirmacion();
    }
}
