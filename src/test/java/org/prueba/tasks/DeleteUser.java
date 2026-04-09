package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.UsersPage;
import org.prueba.util.TestData;

public class DeleteUser implements Task {

    private final String username;

    public DeleteUser(String username) {
        this.username = username;
    }

    @Step("{0} elimina el usuario #username")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitForElement.toBeVisible(UsersPage.actionsButtonForUser(username)),
                Click.on(UsersPage.actionsButtonForUser(username)),
                WaitForElement.toBeVisible(UsersPage.DELETE_BUTTON)
                        .forNoMoreThan(TestData.SHORT_WAIT_SECONDS),
                Click.on(UsersPage.DELETE_BUTTON),
                WaitForElement.toBeVisible(UsersPage.CONFIRM_DELETE_BUTTON)
                        .forNoMoreThan(TestData.SHORT_WAIT_SECONDS),
                Click.on(UsersPage.CONFIRM_DELETE_BUTTON)
        );
    }

    public static DeleteUser byName(String username) {
        return Tasks.instrumented(DeleteUser.class, username);
    }
}
