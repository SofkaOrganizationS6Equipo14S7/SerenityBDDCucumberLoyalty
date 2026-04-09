package org.prueba.questions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.prueba.ui.CommonElements;

public class TheToastMessage implements Question<String> {

    @Step("{0} lee el mensaje del toast de éxito")
    @Override
    public String answeredBy(Actor actor) {
        return CommonElements.TOAST_SUCCESS.resolveFor(actor).getText();
    }

    public static TheToastMessage displayed() {
        return new TheToastMessage();
    }
}
