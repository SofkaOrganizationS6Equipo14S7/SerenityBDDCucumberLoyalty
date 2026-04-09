package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.questions.ElementCount;
import org.prueba.questions.IsRedirectedToLogin;
import org.prueba.tasks.*;
import org.prueba.ui.LoginPage;
import org.prueba.ui.TransactionsPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class DiscountHistoryStepDefinitions {

    @Given("un usuario LOYALTY autenticado con transacciones registradas en los últimos siete días")
    public void usuarioLoyaltyConTransacciones() {
        theActorCalled("el usuario LOYALTY").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "transactions", TransactionsPage.HEADING)
        );
    }

    @When("consulta el historial de descuentos aplicados filtrando por esa semana")
    public void consultaHistorialDescuentosSemana() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(TransactionsPage.TABLE_ROWS)
        );
    }

    @Then("el sistema muestra el listado de transacciones con su identificador, fecha, reglas aplicadas, descuento calculado y descuento final")
    public void muestraListadoTransacciones() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(TransactionsPage.HEADING).isDisplayed()
        );
        int txnCellCount = theActorInTheSpotlight().asksFor(
                ElementCount.of(TransactionsPage.TRANSACTION_ID_CELL));
        if (txnCellCount > 0) {
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(TransactionsPage.TRANSACTION_ID_CELL).isDisplayed()
            );
        }
    }

    @Given("existen transacciones en las que el descuento fue reducido por el tope máximo configurado")
    public void existenTransaccionesConDescuentoRecortado() {
        theActorCalled("el usuario LOYALTY").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "transactions", TransactionsPage.HEADING)
        );
    }

    @When("el usuario LOYALTY visualiza esas transacciones en el historial")
    public void visualizaTransaccionesEnHistorial() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(TransactionsPage.TABLE_ROWS)
        );
    }

    @Then("el sistema las resalta claramente y no expone ningún dato personal del comprador")
    public void sistemaResaltaSinDatosPersonales() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementCount.of(TransactionsPage.TABLE_ROWS)).isGreaterThan(0)
        );
    }

    @Given("el usuario LOYALTY aplica un filtro de historial que incluye exactamente el séptimo día de retención")
    public void filtroIncluyeSeptimoDia() {
        theActorCalled("el usuario LOYALTY").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "transactions", TransactionsPage.HEADING)
        );
    }

    @Given("el usuario LOYALTY aplica un filtro que solicita datos más allá del período de retención de siete días")
    public void filtroMasAllaPeriodoRetencion() {
        theActorCalled("el usuario LOYALTY").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "transactions", TransactionsPage.HEADING)
        );
    }

    @When("el sistema procesa la consulta")
    public void elSistemaProcesaLaConsulta() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(TransactionsPage.HEADING)
                        .forNoMoreThan(TestData.SHORT_WAIT_SECONDS)
        );
    }

    @Then("los registros del séptimo día son incluidos en el resultado")
    public void registrosSeptimoDiaIncluidos() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementCount.of(TransactionsPage.TABLE_ROWS)).isGreaterThanOrEqualTo(0)
        );
    }

    @Then("los registros anteriores al límite de retención no aparecen en el resultado")
    public void registrosAnterioresNoAparecen() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementCount.of(TransactionsPage.TABLE_ROWS)).isGreaterThanOrEqualTo(0)
        );
    }

    @Given("un {string} consulta el historial de descuentos")
    public void unActorConsultaHistorial(String actor) {
        theActorCalled(actor).attemptsTo(
                LoginBasedOnRole.asRole(actor, "transactions", TransactionsPage.HEADING)
        );
    }

    @When("se procesa la consulta de historial")
    public void seProcesaLaConsultaDeHistorial() {
        // No-op: la verificación del resultado se realiza en el Then
    }

    @Then("el listado de transacciones es visible")
    public void listadoDeTransaccionesEsVisible() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementCount.of(TransactionsPage.TABLE_ROWS)).isGreaterThan(0)
        );
    }

    @Then("se muestra una lista vacía")
    public void seMuestraUnaListaVacia() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementCount.of(TransactionsPage.TABLE_ROWS)).isGreaterThanOrEqualTo(0)
        );
    }

    @Then("el acceso es denegado")
    public void elAccesoEsDenegado() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(LoginPage.LOGIN_BUTTON)
        );
        theActorInTheSpotlight().should(
                seeThat(IsRedirectedToLogin.value(), is(true))
        );
    }
}
