package org.prueba.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.questions.IsRedirectedToLogin;
import org.prueba.tasks.LoginAs;
import org.prueba.tasks.Logout;
import org.prueba.tasks.OpenApp;
import org.prueba.tasks.ClearSession;
import org.prueba.ui.DashboardPage;
import org.prueba.ui.LoginPage;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class LogoutStepDefinitions {

    @Given("un administrador con sesión activa")
    public void unAdministradorConSesionActiva() {
        theActorCalled("el administrador").attemptsTo(
                OpenApp.atUrl(TestData.BASE_URL),
                ClearSession.beforeLogin(),
                OpenApp.atUrl(TestData.BASE_URL),
                LoginAs.withCredentials(TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS),
                WaitForElement.toBeVisible(DashboardPage.DASHBOARD_HEADING)
                        .forNoMoreThan(TestData.LONG_WAIT_SECONDS)
        );
    }

    @When("cierra su sesión desde el Dashboard")
    public void cierraSuSesionDesdeElDashboard() {
        theActorInTheSpotlight().attemptsTo(
                Logout.fromDashboard()
        );
    }

    @Then("el sistema finaliza la sesión y cualquier intento de acceder nuevamente es rechazado")
    public void elSistemaFinalizaLaSesion() {
        theActorInTheSpotlight().attemptsTo(
                WaitForElement.toBeVisible(LoginPage.LOGIN_BUTTON),
                Ensure.that(LoginPage.LOGIN_BUTTON).isDisplayed(),
                OpenApp.atUrl(TestData.BASE_URL + TestData.DASHBOARD_PATH),
                WaitForElement.toBeVisible(LoginPage.LOGIN_BUTTON)
        );
        theActorInTheSpotlight().should(
                seeThat(IsRedirectedToLogin.value(), is(true))
        );
    }
}
