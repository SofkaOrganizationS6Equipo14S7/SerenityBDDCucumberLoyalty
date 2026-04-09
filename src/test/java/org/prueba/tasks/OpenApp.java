package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class OpenApp implements Task {

    private final String url;

    public OpenApp(String url) {
        this.url = url;
    }

    @Step("{0} abre la aplicación en #url")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(url));
    }

    public static OpenApp atUrl(String url) {
        return Tasks.instrumented(OpenApp.class, url);
    }
}
