package org.prueba.questions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.prueba.ui.LoginPage;

public class IsRedirectedToLogin implements Question<Boolean> {

    @Step("{0} verifica si fue redirigido al login")
    @Override
    public Boolean answeredBy(Actor actor) {
        return LoginPage.LOGIN_BUTTON.resolveAllFor(actor).stream()
                .anyMatch(element -> element.isDisplayed());
    }

    public static IsRedirectedToLogin value() {
        return new IsRedirectedToLogin();
    }
}
