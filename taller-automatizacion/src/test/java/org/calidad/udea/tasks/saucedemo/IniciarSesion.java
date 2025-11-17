package org.calidad.udea.tasks.saucedemo;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.calidad.udea.ui.saucedemo.LoginPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesion {

    public static Performable abrirPagina() {
        return Task.where("{0} abre la pagina de SauceDemo",
                Open.url("https://www.saucedemo.com/")
        );
    }

    public static Performable conCredenciales() {
        return Task.where("{0} inicia sesion",
                WaitUntil.the(LoginPage.USERNAME, isVisible()).forNoMoreThan(5).seconds(),
                Enter.theValue("standard_user").into(LoginPage.USERNAME),
                Enter.theValue("secret_sauce").into(LoginPage.PASSWORD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
