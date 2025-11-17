package org.calidad.udea.tasks.saucedemo;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.calidad.udea.ui.saucedemo.OverviewPage;

public class FinalizarCompra {

    public static Performable ahora() {
        return Task.where("{0} finaliza la compra",
                Click.on(OverviewPage.FINISH_BUTTON)
        );
    }
}
