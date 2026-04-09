package org.prueba.questions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class IsElementDisplayed implements Question<Boolean> {

    private final Target target;

    public IsElementDisplayed(Target target) {
        this.target = target;
    }

    @Step("{0} verifica si #target está visible")
    @Override
    public Boolean answeredBy(Actor actor) {
        return target.resolveAllFor(actor).stream()
                .anyMatch(element -> element.isDisplayed());
    }

    public static IsElementDisplayed of(Target target) {
        return new IsElementDisplayed(target);
    }
}
