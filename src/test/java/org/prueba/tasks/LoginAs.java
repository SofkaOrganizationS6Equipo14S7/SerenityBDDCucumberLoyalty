package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.LoginPage;
import org.prueba.util.TestData;

public class LoginAs implements Task {

    private final String username;
    private final String password;

    public LoginAs(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Step("{0} inicia sesión como #username")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitForElement.toBeVisible(LoginPage.LOGIN_BUTTON)
                        .forNoMoreThan(TestData.LONG_WAIT_SECONDS),
                Enter.theValue(username).into(LoginPage.USERNAME_INPUT),
                Enter.theValue(password).into(LoginPage.PASSWORD_INPUT),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }

    public static LoginAs withCredentials(String username, String password) {
        return Tasks.instrumented(LoginAs.class, username, password);
    }
}
