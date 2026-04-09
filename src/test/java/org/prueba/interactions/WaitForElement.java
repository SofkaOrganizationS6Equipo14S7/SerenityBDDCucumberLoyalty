package org.prueba.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.prueba.util.TestData;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class WaitForElement implements Interaction {

    private final Target target;
    private final int seconds;

    private WaitForElement(Target target, int seconds) {
        this.target = target;
        this.seconds = seconds;
    }

    @Step("{0} espera a que #target sea visible")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(target, isVisible()).forNoMoreThan(seconds).seconds()
        );
    }

    public static WaitForElement toBeVisible(Target target) {
        return new WaitForElement(target, TestData.DEFAULT_WAIT_SECONDS);
    }

    public WaitForElement forNoMoreThan(int seconds) {
        return new WaitForElement(this.target, seconds);
    }
}
