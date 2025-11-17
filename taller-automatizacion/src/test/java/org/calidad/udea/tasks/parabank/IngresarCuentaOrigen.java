package org.calidad.udea.tasks.parabank;

import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.actions.Click;
import org.calidad.udea.utils.parabank.ParabankContext;
import org.openqa.selenium.By;

public class IngresarCuentaOrigen {

    public static Performable ahora() {
        Target checking = Target.the("checking account link")
                .located(By.xpath("//a[contains(text(),'" + ParabankContext.checkingAccount + "')]"));

        return Task.where("{0} ingresa a la cuenta origen",
                Click.on(checking)
        );
    }
}
