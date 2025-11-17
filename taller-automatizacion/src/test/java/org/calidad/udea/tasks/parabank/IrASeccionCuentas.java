package org.calidad.udea.tasks.parabank;

import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class IrASeccionCuentas {

    private static final Target OVERVIEW_LINK =
            Target.the("accounts overview link")
                    .located(By.linkText("Accounts Overview"));

    public static Performable ahora() {
        return Task.where("{0} ingresa a la seccion de cuentas",
                Click.on(OVERVIEW_LINK)
        );
    }
}
