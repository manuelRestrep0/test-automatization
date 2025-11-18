package org.calidad.udea.tasks.parabank;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPagina implements Task {

    private static final String URL = "https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC";

    public static AbrirPagina abrir() {
        return new AbrirPagina();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(URL)
        );
    }
}
