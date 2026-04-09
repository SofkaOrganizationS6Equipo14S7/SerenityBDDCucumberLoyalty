package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.DashboardPage;
import org.prueba.util.TestData;

public class LoginAndNavigateTo implements Task {

    private final String username;
    private final String password;
    private final String section;
    private final Target sectionHeading;

    public LoginAndNavigateTo(String username, String password, String section, Target sectionHeading) {
        this.username = username;
        this.password = password;
        this.section = section;
        this.sectionHeading = sectionHeading;
    }

    @Step("{0} inicia sesión como #username y navega a #section")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                OpenApp.atUrl(TestData.BASE_URL),
                ClearSession.beforeLogin(),
                OpenApp.atUrl(TestData.BASE_URL),
                LoginAs.withCredentials(username, password),
                WaitForElement.toBeVisible(DashboardPage.DASHBOARD_HEADING)
                        .forNoMoreThan(TestData.LONG_WAIT_SECONDS),
                NavigateTo.section(section),
                WaitForElement.toBeVisible(sectionHeading)
        );
    }

    public static LoginAndNavigateTo asUserToSection(String username, String password,
                                                      String section, Target sectionHeading) {
        return Tasks.instrumented(LoginAndNavigateTo.class, username, password, section, sectionHeading);
    }
}
