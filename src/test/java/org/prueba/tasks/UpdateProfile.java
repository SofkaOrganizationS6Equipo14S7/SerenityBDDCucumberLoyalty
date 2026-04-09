package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.SettingsPage;

public class UpdateProfile implements Task {

    private final String email;

    public UpdateProfile(String email) {
        this.email = email;
    }

    @Step("{0} actualiza el perfil con email #email")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitForElement.toBeVisible(SettingsPage.EMAIL_INPUT),
                Clear.field(SettingsPage.EMAIL_INPUT),
                Enter.theValue(email).into(SettingsPage.EMAIL_INPUT),
                Click.on(SettingsPage.SAVE_PROFILE_BUTTON)
        );
    }

    public static UpdateProfile withEmail(String email) {
        return Tasks.instrumented(UpdateProfile.class, email);
    }
}
