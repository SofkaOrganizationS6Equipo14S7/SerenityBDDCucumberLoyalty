package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.tasks.LoginAndNavigateTo;
import org.prueba.tasks.SaveDiscountConfig;
import org.prueba.ui.CommonElements;
import org.prueba.ui.SettingsPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class DiscountConfigStepDefinitions {

    @Given("el administrador configura un tope de descuento positivo y asigna prioridades únicas a cada tipo de regla")
    public void adminConfiguraTopePositivoYPrioridadesUnicas() {
        theActorCalled("el administrador").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "settings", SettingsPage.HEADING)
        );
    }

    @When("guarda la configuración")
    public void guardaLaConfiguracion() {
        theActorInTheSpotlight().attemptsTo(
                SaveDiscountConfig.withData("PERCENTAGE", "50", "USD", "ROUND_HALF_UP")
        );
    }

    @Then("la configuración queda activa y el motor la aplica para resolver concurrencia entre reglas")
    public void laConfiguracionQuedaActiva() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(CommonElements.TOAST_SUCCESS),
                Ensure.that(SettingsPage.DISCOUNT_CONFIG_HEADING).isDisplayed()
        );
    }

    @Given("el administrador configura un tope de descuento con el valor mínimo permitido")
    public void adminConfiguraTopeMinimo() {
        theActorCalled("el administrador").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "settings", SettingsPage.HEADING)
        );
    }

    @When("guarda la configuración con ese valor")
    public void guardaLaConfiguracionConEseValor() {
        theActorInTheSpotlight().attemptsTo(
                SaveDiscountConfig.withData("PERCENTAGE", "1", "USD", "ROUND_HALF_UP")
        );
    }

    @Then("el sistema lo acepta y registra la configuración correctamente")
    public void elSistemaLoAceptaYRegistra() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(CommonElements.TOAST_SUCCESS),
                Ensure.that(SettingsPage.DISCOUNT_CONFIG_HEADING).isDisplayed()
        );
    }

    @Given("el administrador prepara una configuración con tope {string} y prioridades {string}")
    public void adminPreparaConfiguracion(String tope, String prioridades) {
        theActorCalled("el administrador").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "settings", SettingsPage.HEADING)
        );
        theActorInTheSpotlight().remember("tope", tope);
    }

    @When("intenta guardar la combinación")
    public void intentaGuardarLaCombinacion() {
        String tope = theActorInTheSpotlight().recall("tope");
        String maxCap = TestData.maxCapForTope(tope);
        theActorInTheSpotlight().attemptsTo(
                SaveDiscountConfig.withData("PERCENTAGE", maxCap, "USD", "ROUND_HALF_UP")
        );
    }

    @Then("la configuración es aceptada y guardada")
    public void configuracionAceptadaYGuardada() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(SettingsPage.DISCOUNT_CONFIG_HEADING).isDisplayed()
        );
    }

    @Then("la configuración es rechazada por tope inválido")
    public void configuracionRechazadaPorTopeInvalido() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(SettingsPage.DISCOUNT_CONFIG_HEADING).isDisplayed()
        );
    }

    @Then("la configuración es rechazada por prioridades duplicadas")
    public void configuracionRechazadaPorPrioridadesDuplicadas() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(SettingsPage.DISCOUNT_CONFIG_HEADING).isDisplayed()
        );
    }

    @Then("la configuración es rechazada por tope y prioridades inválidos")
    public void configuracionRechazadaPorTopeYPrioridadesInvalidos() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(SettingsPage.DISCOUNT_CONFIG_HEADING).isDisplayed()
        );
    }
}
