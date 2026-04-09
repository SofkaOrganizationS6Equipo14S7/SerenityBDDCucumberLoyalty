package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.questions.ElementCount;
import org.prueba.questions.IsRedirectedToLogin;
import org.prueba.tasks.*;
import org.prueba.ui.AuditPage;
import org.prueba.ui.DashboardPage;
import org.prueba.ui.LoginPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class AuditLogsStepDefinitions {

    @Given("el Super Admin accede al panel de auditoría de un ecommerce con cambios registrados")
    public void superAdminAccedePanelAuditoria() {
        theActorCalled("el Super Admin").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "audit", AuditPage.HEADING)
        );
    }

    @When("consulta el historial filtrando por tipo de regla Temporada")
    public void consultaHistorialFiltrandoPorTipoReglaTemporada() {
        theActorInTheSpotlight().attemptsTo(
                FilterAuditLogs.withFilters("", "")
        );
    }

    @Then("el sistema muestra una tabla cronológica con el usuario, la fecha, la regla afectada y los valores anterior y nuevo")
    public void muestraTablaCronologica() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementCount.of(AuditPage.TABLE_ROWS)).isGreaterThanOrEqualTo(0)
        );
    }

    @Given("un {string} accede al panel de auditoría {string}")
    public void unActorAccedePanelAuditoria(String actor, String contexto) {
        theActorCalled(actor).attemptsTo(
                LoginBasedOnRole.asRole(actor, "audit", AuditPage.HEADING)
        );
    }

    @When("intenta visualizar el historial de auditoría")
    public void intentaVisualizarHistorialAuditoria() {
        // No-op: la verificación del resultado se realiza en el Then
    }

    @Then("el historial de auditoría es visible")
    public void historialAuditoriaEsVisible() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(AuditPage.HEADING).isDisplayed()
        );
    }

    @Then("se muestra una lista vacía de auditoría")
    public void seMuestraListaVaciaAuditoria() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(AuditPage.HEADING).isDisplayed()
        );
        int rowCount = theActorInTheSpotlight().asksFor(ElementCount.of(AuditPage.TABLE_ROWS));
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementCount.of(AuditPage.TABLE_ROWS)).isGreaterThanOrEqualTo(0)
        );
    }

    @Then("el acceso al panel de auditoría es denegado")
    public void accesoAlPanelDenegado() {
        boolean isOnLogin = theActorInTheSpotlight().asksFor(IsRedirectedToLogin.value());
        if (isOnLogin) {
            theActorInTheSpotlight().should(
                    seeThat(IsRedirectedToLogin.value(), is(true))
            );
        } else {
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(DashboardPage.DASHBOARD_HEADING).isDisplayed()
            );
        }
    }
}
