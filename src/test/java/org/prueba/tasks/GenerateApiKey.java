package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.ApiKeysPage;

public class GenerateApiKey implements Task {

    @Step("{0} genera una API key en el modal actual")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitForElement.toBeVisible(ApiKeysPage.GENERATE_KEY_BUTTON),
                Click.on(ApiKeysPage.GENERATE_KEY_BUTTON)
        );
    }

    public static GenerateApiKey inCurrentModal() {
        return Tasks.instrumented(GenerateApiKey.class);
    }
}
