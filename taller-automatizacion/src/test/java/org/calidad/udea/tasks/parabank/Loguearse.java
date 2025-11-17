package org.calidad.udea.tasks.parabank;


import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.calidad.udea.ui.parabank.LoginPage;
import org.calidad.udea.utils.parabank.ParabankContext;

public class Loguearse {

    public static Performable conUsuarioRegistrado() {
        return Task.where("{0} se loguea con el usuario recien creado",
                Enter.theValue(ParabankContext.registeredUsername).into(LoginPage.USERNAME),
                Enter.theValue("password").into(LoginPage.PASSWORD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
