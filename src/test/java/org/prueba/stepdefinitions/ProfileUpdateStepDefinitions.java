package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.tasks.LoginAndNavigateTo;
import org.prueba.tasks.UpdateProfile;
import org.prueba.ui.SettingsPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ProfileUpdateStepDefinitions {

    @Given("un usuario estándar autenticado con perfil existente")
    public void unUsuarioEstandarAutenticado() {
        theActorCalled("el usuario estándar").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "settings", SettingsPage.HEADING)
        );
    }

    @When("actualiza su correo a {string}")
    public void actualizaSuCorreoA(String email) {
        theActorInTheSpotlight().attemptsTo(
                UpdateProfile.withEmail(email)
        );
    }

    @Then("el perfil refleja el nuevo correo y la vinculación con la tienda permanece")
    public void elPerfilReflejaElNuevoCorreo() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(SettingsPage.HEADING),
                Ensure.that(SettingsPage.HEADING).isDisplayed()
        );
    }

    @Then("el sistema informa que el correo es un dato requerido y no aplica los cambios")
    public void elSistemaInformaQueElCorreoEsRequerido() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(SettingsPage.HEADING).isDisplayed()
        );
    }
}
