package org.prueba.questions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class FirstCellText implements Question<String> {

    private final Target target;

    public FirstCellText(Target target) {
        this.target = target;
    }

    @Step("{0} obtiene el texto de la primera celda de #target")
    @Override
    public String answeredBy(Actor actor) {
        String fullText = target.resolveAllFor(actor).get(0).getText();
        return fullText.split("\\n")[0];
    }

    public static FirstCellText of(Target target) {
        return new FirstCellText(target);
    }
}
