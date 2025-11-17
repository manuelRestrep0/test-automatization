package org.calidad.udea.tasks.parabank;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.calidad.udea.ui.parabank.RegisterPage;
import org.calidad.udea.utils.parabank.ParabankContext;

public class RegistrarUsuario {

    public static Performable nuevo() {

        String usuario = "user" + System.currentTimeMillis();
        ParabankContext.registeredUsername = usuario;

        return Task.where("{0} registra un nuevo usuario",
                Enter.theValue("Juan").into(RegisterPage.FIRST_NAME),
                Enter.theValue("Restrepo").into(RegisterPage.LAST_NAME),
                Enter.theValue("Calle 123").into(RegisterPage.ADDRESS),
                Enter.theValue("Medellin").into(RegisterPage.CITY),
                Enter.theValue("Antioquia").into(RegisterPage.STATE),
                Enter.theValue("050001").into(RegisterPage.ZIP),
                Enter.theValue("3000000000").into(RegisterPage.PHONE),
                Enter.theValue("12345").into(RegisterPage.SSN),
                Enter.theValue(usuario).into(RegisterPage.USERNAME),
                Enter.theValue("password").into(RegisterPage.PASSWORD),
                Enter.theValue("password").into(RegisterPage.CONFIRM_PASSWORD),
                Click.on(RegisterPage.REGISTER_BUTTON)
        );
    }
}