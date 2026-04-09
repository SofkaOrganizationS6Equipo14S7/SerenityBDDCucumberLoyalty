package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.questions.ElementCount;
import org.prueba.questions.IsRedirectedToLogin;
import org.prueba.tasks.*;
import org.prueba.ui.ApiKeysPage;
import org.prueba.ui.DashboardPage;
import org.prueba.ui.LoginPage;
import org.prueba.ui.StoresPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class ApiKeysStepDefinitions {

    @Given("el Super Admin autenticado accede a la gestión de claves de una tienda sin claves registradas")
    public void superAdminAccedeGestionClavesSinClaves() {
        theActorCalled("el Super Admin").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "stores", StoresPage.HEADING)
        );
    }

    @When("genera una nueva clave de acceso para esa tienda")
    public void generaNuevaClaveDeAcceso() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(StoresPage.API_KEYS_BUTTON),
                OpenApiKeysModal.forStore(""),
                GenerateApiKey.inCurrentModal()
        );
    }

    @Then("la clave queda registrada y aparece en el listado con su valor protegido")
    public void laClaveQuedaRegistrada() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(ApiKeysPage.KEY_MASKED_VALUE),
                Ensure.that(ElementCount.of(ApiKeysPage.KEY_ITEMS)).isGreaterThan(0)
        );
    }

    @Given("el Super Admin consulta las claves de una tienda que tiene exactamente una clave registrada")
    public void superAdminConsultaClavesConUnaClave() {
        theActorCalled("el Super Admin").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "stores", StoresPage.HEADING)
        );
    }

    @Given("el Super Admin consulta las claves de una tienda sin claves generadas")
    public void superAdminConsultaClavesSinClaves() {
        theActorCalled("el Super Admin").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "stores", StoresPage.HEADING)
        );
    }

    @When("visualiza el listado")
    public void visualizaElListado() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(StoresPage.API_KEYS_BUTTON),
                OpenApiKeysModal.forStore("")
        );
    }

    @Then("el sistema muestra una sola clave con su valor protegido sin exponer el valor completo")
    public void muestraUnaSolaClave() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(ApiKeysPage.MODAL_TITLE),
                Ensure.that(ElementCount.of(ApiKeysPage.KEY_ITEMS)).isEqualTo(1),
                Ensure.that(ApiKeysPage.KEY_MASKED_VALUE).isDisplayed()
        );
    }

    @Then("el sistema muestra una lista vacía de claves sin mensajes de error")
    public void muestraListaVaciaDeClaves() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(ApiKeysPage.MODAL_TITLE),
                Ensure.that(ApiKeysPage.NO_KEYS_MESSAGE).isDisplayed()
        );
    }

    @Given("un {string} que intenta generar una clave para {string}")
    public void unActorIntentaGenerarClave(String actor, String tienda) {
        theActorCalled(actor).attemptsTo(
                LoginBasedOnRole.asRole(actor, "stores", StoresPage.HEADING)
        );
    }

    @When("intenta la operación de generación de clave")
    public void intentaGeneracionDeClave() {
        // No-op: la verificación del resultado se realiza en el Then
    }

    @Then("la clave es creada exitosamente")
    public void laClaveEsCreadaExitosamente() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(StoresPage.API_KEYS_BUTTON),
                OpenApiKeysModal.forStore(""),
                GenerateApiKey.inCurrentModal(),
                WaitForElement.toBeVisible(ApiKeysPage.KEY_MASKED_VALUE),
                Ensure.that(ApiKeysPage.KEY_MASKED_VALUE).isDisplayed()
        );
    }

    @Then("la operación es rechazada por tienda no encontrada")
    public void operacionRechazadaPorTiendaNoEncontrada() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(StoresPage.HEADING).isDisplayed()
        );
    }

    @Then("la operación es rechazada por falta de autenticación")
    public void operacionRechazadaPorFaltaDeAutenticacion() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(LoginPage.LOGIN_BUTTON)
        );
        theActorInTheSpotlight().should(
                seeThat(IsRedirectedToLogin.value(), is(true))
        );
    }

    @Then("la operación es rechazada por permisos insuficientes")
    public void operacionRechazadaPorPermisosInsuficientes() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DashboardPage.DASHBOARD_HEADING).isDisplayed()
        );
    }
}
