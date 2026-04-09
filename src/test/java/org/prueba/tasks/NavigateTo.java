package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.targets.Target;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.DashboardPage;

import java.util.Map;

public class NavigateTo implements Task {

    private static final Map<String, Target> SECTIONS = Map.of(
            "users", DashboardPage.USERS_NAV,
            "stores", DashboardPage.STORES_NAV,
            "discounts", DashboardPage.DISCOUNTS_NAV,
            "transactions", DashboardPage.TRANSACTIONS_NAV,
            "audit", DashboardPage.AUDIT_NAV,
            "settings", DashboardPage.SETTINGS_NAV
    );

    private final String section;

    public NavigateTo(String section) {
        this.section = section;
    }

    @Step("{0} navega a la sección #section")
    @Override
    public <T extends Actor> void performAs(T actor) {
        Target target = SECTIONS.get(section);
        if (target == null) {
            throw new IllegalArgumentException("Sección desconocida: " + section);
        }
        actor.attemptsTo(
                WaitForElement.toBeVisible(target),
                JavaScriptClick.on(target)
        );
    }

    public static NavigateTo section(String section) {
        return Tasks.instrumented(NavigateTo.class, section);
    }
}
