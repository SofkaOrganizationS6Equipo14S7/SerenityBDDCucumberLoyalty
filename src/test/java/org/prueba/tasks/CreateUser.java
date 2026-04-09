package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.UsersPage;

import java.util.ArrayList;
import java.util.List;

public class CreateUser implements Task {

    private final String username;
    private final String email;
    private final String password;
    private final String roleLabel;

    public CreateUser(String username, String email, String password, String roleLabel) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.roleLabel = roleLabel;
    }

    @Step("{0} crea el usuario #username con email #email y rol #roleLabel")
    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Performable> steps = new ArrayList<>(List.of(
                WaitForElement.toBeVisible(UsersPage.ADD_USER_BUTTON),
                Click.on(UsersPage.ADD_USER_BUTTON),
                WaitForElement.toBeVisible(UsersPage.MODAL_NAME_INPUT),
                Clear.field(UsersPage.MODAL_NAME_INPUT),
                Enter.theValue(username).into(UsersPage.MODAL_NAME_INPUT),
                Clear.field(UsersPage.MODAL_EMAIL_INPUT),
                Enter.theValue(email).into(UsersPage.MODAL_EMAIL_INPUT),
                Clear.field(UsersPage.MODAL_PASSWORD_INPUT),
                Enter.theValue(password).into(UsersPage.MODAL_PASSWORD_INPUT)
        ));

        if (roleLabel != null && !roleLabel.isEmpty()) {
            steps.add(SelectFromOptions.byVisibleText(roleLabel.replace("_", " "))
                    .from(UsersPage.MODAL_ROLE_SELECT));
        }

        steps.add(Click.on(UsersPage.SEND_INVITE_BUTTON));
        actor.attemptsTo(steps.toArray(new Performable[0]));
    }

    public static CreateUser withData(String username, String email, String password, String roleLabel) {
        return Tasks.instrumented(CreateUser.class, username, email, password, roleLabel);
    }

    public static CreateUserBuilder named(String username) {
        return new CreateUserBuilder(username);
    }

    public static class CreateUserBuilder {
        private final String username;
        private String email = "";
        private String password = "";
        private String roleLabel = "";

        private CreateUserBuilder(String username) {
            this.username = username;
        }

        public CreateUserBuilder withEmail(String email) {
            this.email = email;
            return this;
        }

        public CreateUserBuilder withPassword(String password) {
            this.password = password;
            return this;
        }

        public CreateUserBuilder withRole(String roleLabel) {
            this.roleLabel = roleLabel;
            return this;
        }

        public CreateUser build() {
            return Tasks.instrumented(CreateUser.class, username, email, password, roleLabel);
        }
    }
}
