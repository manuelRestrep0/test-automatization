package org.calidad.udea.questions.parabank;

import net.serenitybdd.screenplay.*;
import org.calidad.udea.ui.parabank.AccountActivityPage;

public class TransaccionVisible implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return AccountActivityPage.ANY_DEBIT_TRANSACTION.resolveFor(actor).isVisible();
    }

    public static TransaccionVisible enLaCuenta() {
        return new TransaccionVisible();
    }
}
