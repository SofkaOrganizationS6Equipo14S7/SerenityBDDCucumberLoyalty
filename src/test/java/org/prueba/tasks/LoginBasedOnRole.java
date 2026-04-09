package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.DashboardPage;
import org.prueba.util.TestData;

public class LoginBasedOnRole implements Task {

    private final String role;
    private final String targetSection;
    private final Target sectionHeading;

    public LoginBasedOnRole(String role, String targetSection, Target sectionHeading) {
        this.role = role;
        this.targetSection = targetSection;
        this.sectionHeading = sectionHeading;
    }

    @Step("{0} accede como #role a la sección #targetSection")
    @Override
    public <T extends Actor> void performAs(T actor) {
        if (isUnauthenticatedUser(role)) {
            actor.attemptsTo(
                    OpenApp.atUrl(TestData.BASE_URL + "/" + targetSection)
            );
            return;
        }

        String user = TestData.usernameForRole(role);
        String pass = TestData.passwordForRole(role);

        actor.attemptsTo(
                OpenApp.atUrl(TestData.BASE_URL),
                ClearSession.beforeLogin(),
                OpenApp.atUrl(TestData.BASE_URL)
        );

        if (canNavigateToSection(role)) {
            actor.attemptsTo(
                    LoginAs.withCredentials(user, pass),
                    WaitForElement.toBeVisible(DashboardPage.DASHBOARD_HEADING)
                            .forNoMoreThan(TestData.LONG_WAIT_SECONDS),
                    NavigateTo.section(targetSection),
                    WaitForElement.toBeVisible(sectionHeading)
            );
        } else {
            actor.attemptsTo(
                    LoginAs.withCredentials(user, pass),
                    WaitForElement.toBeVisible(DashboardPage.DASHBOARD_HEADING)
                            .forNoMoreThan(TestData.LONG_WAIT_SECONDS),
                    OpenApp.atUrl(TestData.BASE_URL + "/" + targetSection)
            );
        }
    }

    private boolean isUnauthenticatedUser(String role) {
        return role.toLowerCase().contains("sin sesión");
    }

    private boolean canNavigateToSection(String role) {
        return "Super Admin".equals(role) || "SUPER_ADMIN".equals(role)
                || role.startsWith("usuario LOYALTY");
    }

    public static LoginBasedOnRole asRole(String role, String section, Target heading) {
        return Tasks.instrumented(LoginBasedOnRole.class, role, section, heading);
    }
}
