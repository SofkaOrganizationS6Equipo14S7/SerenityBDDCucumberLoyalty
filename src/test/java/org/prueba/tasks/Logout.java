package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.DashboardPage;
import org.prueba.util.TestData;

public class Logout implements Task {

    @Step("{0} cierra sesión")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitForElement.toBeVisible(DashboardPage.USER_MENU_BUTTON),
                Click.on(DashboardPage.USER_MENU_BUTTON),
                WaitForElement.toBeVisible(DashboardPage.SIGN_OUT_BUTTON)
                        .forNoMoreThan(TestData.SHORT_WAIT_SECONDS),
                Click.on(DashboardPage.SIGN_OUT_BUTTON)
        );
    }

    public static Logout fromDashboard() {
        return Tasks.instrumented(Logout.class);
    }
}
