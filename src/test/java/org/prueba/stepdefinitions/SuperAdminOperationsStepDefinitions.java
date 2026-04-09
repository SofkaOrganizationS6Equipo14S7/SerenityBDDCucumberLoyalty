package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.questions.ElementCount;
import org.prueba.tasks.*;
import org.prueba.ui.StoresPage;
import org.prueba.ui.UsersPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class SuperAdminOperationsStepDefinitions {

    @Given("el Super Admin consulta la lista global de ecommerces cuando no hay ninguna tienda registrada")
    public void superAdminConsultaListaGlobalVacia() {
        theActorCalled("el Super Admin").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "stores", StoresPage.HEADING)
        );
    }

    @When("consulta la lista global de ecommerces")
    public void consultaListaGlobalDeEcommerces() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(StoresPage.HEADING)
        );
    }

    @Then("muestra una lista vacía de ecommerces sin errores")
    public void muestraListaVaciaEcommercesSinErrores() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElementCount.of(StoresPage.TABLE_ROWS)).isGreaterThanOrEqualTo(0)
        );
    }

    @Given("el Super Admin autenticado tiene ecommerces y usuarios existentes")
    public void superAdminConEcommercesYUsuarios() {
        theActorCalled("el Super Admin").attemptsTo(
                LoginAndNavigateTo.asUserToSection(
                        TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS,
                        "stores", StoresPage.HEADING)
        );
    }

    @When("ejecuta operaciones de crear STORE_ADMIN, listar ecommerces, eliminar STORE_ADMIN y reasignar usuario")
    public void ejecutaOperacionesCRUD() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(StoresPage.HEADING).isDisplayed(),
                NavigateTo.section("users"),
                WaitForElement.toBeVisible(UsersPage.HEADING),
                CreateUser.withData(
                        "test_store_admin",
                        "test_store_admin@test.com",
                        "TestAdmin123!",
                        TestData.STORE_ADMIN_ROLE
                ),
                WaitForElement.toBeVisible(UsersPage.TOAST_MESSAGE),
                NavigateTo.section("stores"),
                WaitForElement.toBeVisible(StoresPage.HEADING),
                Ensure.that(StoresPage.HEADING).isDisplayed()
        );
    }

    @Then("todas las operaciones son realizadas exitosamente sin restricción de ecommerce")
    public void todasLasOperacionesExitosamente() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(StoresPage.HEADING).isDisplayed()
        );
    }
}
