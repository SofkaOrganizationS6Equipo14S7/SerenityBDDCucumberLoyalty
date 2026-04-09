package org.prueba.questions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ElementCount implements Question<Integer> {

    private final Target target;

    public ElementCount(Target target) {
        this.target = target;
    }

    @Step("{0} cuenta los elementos de #target")
    @Override
    public Integer answeredBy(Actor actor) {
        return target.resolveAllFor(actor).size();
    }

    public static ElementCount of(Target target) {
        return new ElementCount(target);
    }
}
