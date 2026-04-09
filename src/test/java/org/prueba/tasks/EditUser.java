package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.UsersPage;
import org.prueba.util.TestData;

public class EditUser implements Task {

    private final String username;
    private final String newName;
    private final String newEmail;

    public EditUser(String username, String newName, String newEmail) {
        this.username = username;
        this.newName = newName;
        this.newEmail = newEmail;
    }

    @Step("{0} edita el usuario #username con nombre=#newName email=#newEmail")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitForElement.toBeVisible(UsersPage.actionsButtonForUser(username)),
                Click.on(UsersPage.actionsButtonForUser(username)),
                WaitForElement.toBeVisible(UsersPage.EDIT_BUTTON)
                        .forNoMoreThan(TestData.SHORT_WAIT_SECONDS),
                Click.on(UsersPage.EDIT_BUTTON),
                WaitForElement.toBeVisible(UsersPage.MODAL_NAME_INPUT),
                Clear.field(UsersPage.MODAL_NAME_INPUT),
                Enter.theValue(newName).into(UsersPage.MODAL_NAME_INPUT),
                Clear.field(UsersPage.MODAL_EMAIL_INPUT),
                Enter.theValue(newEmail).into(UsersPage.MODAL_EMAIL_INPUT),
                Click.on(UsersPage.SAVE_CHANGES_BUTTON)
        );
    }

    public static EditUser withData(String username, String newName, String newEmail) {
        return Tasks.instrumented(EditUser.class, username, newName, newEmail);
    }

    public static EditUserBuilder forUser(String username) {
        return new EditUserBuilder(username);
    }

    public static class EditUserBuilder {
        private final String username;
        private String newName;
        private String newEmail;

        private EditUserBuilder(String username) {
            this.username = username;
        }

        public EditUserBuilder changingNameTo(String newName) {
            this.newName = newName;
            return this;
        }

        public EditUserBuilder changingEmailTo(String newEmail) {
            this.newEmail = newEmail;
            return this;
        }

        public EditUser build() {
            return Tasks.instrumented(EditUser.class, username, newName, newEmail);
        }
    }
}
