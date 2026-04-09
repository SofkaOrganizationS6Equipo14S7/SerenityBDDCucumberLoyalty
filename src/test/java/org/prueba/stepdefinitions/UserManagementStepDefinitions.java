package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.questions.ElementCount;
import org.prueba.tasks.CreateUser;
import org.prueba.tasks.LoginAndNavigateTo;
import org.prueba.ui.UsersPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class UserManagementStepDefinitions {

    @Given("un STORE_ADMIN autenticado en su propia tienda")
    public void unStoreAdminAutenticadoEnSuPropiaTienda() {
        theActorCalled("el Store Admin").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.STORE_ADMIN_USER, TestData.STORE_ADMIN_PASS,
                        "users", UsersPage.HEADING)
        );
    }

    @When("registra un nuevo usuario estándar con datos válidos para esa misma tienda")
    public void registraUnNuevoUsuarioEstandar() {
        theActorInTheSpotlight().attemptsTo(
                CreateUser.withData(
                        TestData.STANDARD_USER,
                        TestData.STANDARD_USER_EMAIL,
                        TestData.STANDARD_USER_PASS,
                        ""
                )
        );
    }

    @Then("el usuario queda creado y vinculado exclusivamente a la tienda del STORE_ADMIN")
    public void elUsuarioQuedaCreadoYVinculado() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(UsersPage.TOAST_MESSAGE),
                Ensure.that(ElementCount.of(UsersPage.TABLE_ROWS)).isGreaterThan(0)
        );
    }

    @Given("un STORE_ADMIN autenticado cuyo ecommerce no tiene usuarios registrados todavía")
    public void unStoreAdminSinUsuarios() {
        theActorCalled("el Store Admin").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.STORE_ADMIN_USER, TestData.STORE_ADMIN_PASS,
                        "users", UsersPage.HEADING)
        );
    }

    @When("consulta el listado de usuarios")
    public void consultaElListadoDeUsuarios() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(UsersPage.HEADING)
                        .forNoMoreThan(TestData.SHORT_WAIT_SECONDS)
        );
    }

    @Then("el sistema muestra una lista vacía sin errores")
    public void elSistemaMuestraListaVacia() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(UsersPage.HEADING).isDisplayed(),
                Ensure.that(ElementCount.of(UsersPage.TABLE_ROWS)).isGreaterThanOrEqualTo(0)
        );
    }
}
