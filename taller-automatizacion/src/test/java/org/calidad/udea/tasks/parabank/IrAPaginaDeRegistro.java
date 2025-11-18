package org.calidad.udea.tasks.parabank;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import static org.calidad.udea.ui.parabank.HomePage.REGISTER_LINK;

public class IrAPaginaDeRegistro implements Task {

    public static IrAPaginaDeRegistro ahora() {
        return new IrAPaginaDeRegistro();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(REGISTER_LINK)
        );
    }
}
