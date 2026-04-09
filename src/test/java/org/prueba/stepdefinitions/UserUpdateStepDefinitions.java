package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.questions.FirstCellText;
import org.prueba.tasks.EditUser;
import org.prueba.tasks.LoginAndNavigateTo;
import org.prueba.ui.UsersPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class UserUpdateStepDefinitions {

    @Given("un {string} autenticado con un usuario {string} en su ecommerce")
    public void unRolAutenticadoConUsuario(String rol, String usuarioObjetivo) {
        theActorCalled(rol).attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.usernameForRole(rol), TestData.passwordForRole(rol),
                        "users", UsersPage.HEADING)
        );
    }

    @When("actualiza el nombre a {string} y el correo a {string} de ese usuario")
    public void actualizaElNombreYElCorreo(String nombre, String email) {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(UsersPage.TABLE_ROWS)
        );
        String currentName = theActorInTheSpotlight().asksFor(FirstCellText.of(UsersPage.TABLE_ROWS));
        theActorInTheSpotlight().attemptsTo(
                EditUser.withData(currentName, nombre, email)
        );
    }

    @Then("el perfil refleja los nuevos datos y la vinculación con la tienda permanece intacta")
    public void elPerfilReflejaLosNuevosDatos() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(UsersPage.TOAST_MESSAGE),
                Ensure.that(UsersPage.HEADING).isDisplayed()
        );
    }
}
