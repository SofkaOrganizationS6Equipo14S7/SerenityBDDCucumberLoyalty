package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.LoginPage;

public class VerifyAccessDenied implements Task {

    @Step("{0} verifica que el acceso fue denegado (redirigido al login)")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitForElement.toBeVisible(LoginPage.LOGIN_BUTTON),
                Ensure.that(LoginPage.LOGIN_BUTTON).isDisplayed()
        );
    }

    public static VerifyAccessDenied onLoginPage() {
        return Tasks.instrumented(VerifyAccessDenied.class);
    }
}
