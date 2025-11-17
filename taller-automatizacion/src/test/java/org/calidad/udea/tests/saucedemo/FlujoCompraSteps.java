package org.calidad.udea.tests.saucedemo;

import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.calidad.udea.questions.saucedemo.*;
import org.calidad.udea.tasks.saucedemo.*;
import org.openqa.selenium.WebDriver;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public class FlujoCompraSteps {

    @Managed(driver = "firefox")
    WebDriver navegador;

    Actor usuario = Actor.named("comprador");

    @Before
    public void setup() {
        usuario.can(BrowseTheWeb.with(navegador));
    }

    @Dado("que el usuario ingresa a la pagina de SauceDemo")
    public void queElUsuarioIngresaALaPaginaDeSauceDemo() {
        usuario.attemptsTo(IniciarSesion.abrirPagina());
    }

    @Cuando("inicia sesion correctamente")
    public void iniciaSesionCorrectamente() {
        usuario.attemptsTo(IniciarSesion.conCredenciales());
    }

    @Cuando("agrega dos productos al carrito")
    public void agregaDosProductosAlCarrito() {
        usuario.attemptsTo(AgregarDosProductos.enInventario());
    }

    @Entonces("el indicador del carrito debe mostrar {string}")
    public void elIndicadorDelCarritoDebeMostrar(String cantidad) {
        assertThat(usuario.asksFor(CarritoCount.valor()), is(Integer.parseInt(cantidad)));
    }

    @Cuando("abre el carrito")
    public void abreElCarrito() {
        usuario.attemptsTo(AbrirCarrito.ahora());
    }

    @Entonces("los dos productos deben estar visibles")
    public void losDosProductosDebenEstarVisibles() {
        assertThat(usuario.asksFor(ProductosVisibles.enCarrito()), is(true));
    }

    @Entonces("los precios del carrito deben coincidir con los del inventario")
    public void losPreciosDelCarritoDebenCoincidirConLosDelInventario() {
        assertThat(usuario.asksFor(PreciosCoinciden.correctamente()), is(true));
    }

    @Cuando("inicia el proceso de compra")
    public void iniciaElProcesoDeCompra() {
        usuario.attemptsTo(IniciarCompra.proceso());
    }

    @Cuando("completa el formulario de checkout")
    public void completaElFormularioDeCheckout() {
        usuario.attemptsTo(CompletarCheckout.conDatos());
    }

    @Entonces("debe mostrarse la pagina de resumen")
    public void debeMostrarseLaPaginaDeResumen() {
        assertThat(usuario.asksFor(PaginaOverviewVisible.esVisible()), is(true));
    }

    @Entonces("el subtotal debe ser correcto")
    public void elSubtotalDebeSerCorrecto() {
        assertThat(usuario.asksFor(SubtotalCorrecto.esCorrecto()), is(true));
    }

    @Entonces("el total final debe incluir impuestos correctamente")
    public void elTotalFinalDebeIncluirImpuestosCorrectamente() {
        assertThat(usuario.asksFor(TotalCorrecto.esCorrecto()), is(true));
    }

    @Cuando("finaliza la compra")
    public void finalizaLaCompra() {
        usuario.attemptsTo(FinalizarCompra.ahora());
    }

    @Entonces("debe mostrarse el mensaje de confirmacion {string}")
    public void debeMostrarseElMensajeDeConfirmacion(String mensaje) {
        assertThat(usuario.asksFor(MensajeConfirmacion.texto()), is(mensaje));
    }
}
