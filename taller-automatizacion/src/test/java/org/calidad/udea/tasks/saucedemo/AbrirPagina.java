package org.calidad.udea.tasks.saucedemo;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPagina {

    public static Performable enSauceDemo() {
        return Task.where("{0} abre la página de SauceDemo",
                Open.url("https://www.saucedemo.com/")
        );
    }
}
