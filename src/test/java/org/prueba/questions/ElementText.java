package org.prueba.questions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ElementText implements Question<String> {

    private final Target target;

    public ElementText(Target target) {
        this.target = target;
    }

    @Step("{0} obtiene el texto de #target")
    @Override
    public String answeredBy(Actor actor) {
        return target.resolveFor(actor).getText();
    }

    public static ElementText of(Target target) {
        return new ElementText(target);
    }
}
