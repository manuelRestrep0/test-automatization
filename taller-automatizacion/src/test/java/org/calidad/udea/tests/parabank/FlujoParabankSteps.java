package org.calidad.udea.tests.parabank;

import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import org.calidad.udea.questions.parabank.TransaccionVisible;
import org.calidad.udea.tasks.parabank.*;
import org.openqa.selenium.WebDriver;


public class FlujoParabankSteps {

    @Managed(driver = "firefox")
    WebDriver navegador;

    Actor usuario = Actor.named("usuario");

    @Before
    public void setup() {
        usuario.can(BrowseTheWeb.with(navegador));
    }

    @Dado("que el usuario se registra en Parabank")
    public void registro() {
        usuario.attemptsTo(
                AbrirPagina.abrir(),
                IrAPaginaDeRegistro.ahora(),
                RegistrarUsuario.nuevo(),
                IrASeccionCuentas.ahora(),
                CapturarCuentas.ahora()
        );
    }

    @Cuando("solicita un loan exitosamente")
    public void solicitaLoan() {
        usuario.attemptsTo(
                IrAPaginaLoan.ahora(),
                SolicitarLoan.ahora(),
                IrASeccionCuentas.ahora(),
                CapturarCuentas.ahora()
        );
    }

    @Cuando("transfiere la mitad del valor del loan a otra cuenta")
    public void transferencia() {
        usuario.attemptsTo(
                IrATransferPage.ahora(),
                TransferirFondos.mitadDelLoan()
        );
    }

    @Cuando("ingresa a la seccion donde visualiza la informacion de sus cuentas")
    public void overview() {
        usuario.attemptsTo(
                IrASeccionCuentas.ahora(),
                CapturarCuentas.ahora()
        );
    }

    @Cuando("ingresa a la cuenta desde donde se hizo la transferencia")
    public void ingresarCuenta() {
        usuario.attemptsTo(
                IngresarCuentaOrigen.ahora()
        );
    }

    @Entonces("debe visualizar la transaccion de salida por el valor transferido")
    public void validarTransaccion() {
        assertThat(
                usuario.asksFor(TransaccionVisible.enLaCuenta()),
                is(true)
        );
    }
}
