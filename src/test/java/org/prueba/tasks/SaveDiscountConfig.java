package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.SettingsPage;

import java.util.ArrayList;
import java.util.List;

public class SaveDiscountConfig implements Task {

    private final String capType;
    private final String maxCap;
    private final String currency;
    private final String roundingRule;

    public SaveDiscountConfig(String capType, String maxCap, String currency, String roundingRule) {
        this.capType = capType;
        this.maxCap = maxCap;
        this.currency = currency;
        this.roundingRule = roundingRule;
    }

    @Step("{0} guarda configuración de descuento: tipo=#capType tope=#maxCap moneda=#currency redondeo=#roundingRule")
    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Performable> steps = new ArrayList<>();
        steps.add(WaitForElement.toBeVisible(SettingsPage.DISCOUNT_CONFIG_HEADING));

        if (capType != null && !capType.isEmpty()) {
            steps.add(SelectFromOptions.byValue(capType).from(SettingsPage.CAP_TYPE_SELECT));
        }

        steps.add(Clear.field(SettingsPage.MAX_CAP_INPUT));
        steps.add(Enter.theValue(maxCap).into(SettingsPage.MAX_CAP_INPUT));
        steps.add(Clear.field(SettingsPage.CURRENCY_INPUT));
        steps.add(Enter.theValue(currency).into(SettingsPage.CURRENCY_INPUT));

        if (roundingRule != null && !roundingRule.isEmpty()) {
            steps.add(SelectFromOptions.byValue(roundingRule).from(SettingsPage.ROUNDING_RULE_SELECT));
        }

        steps.add(Click.on(SettingsPage.SAVE_CONFIG_BUTTON));
        actor.attemptsTo(steps.toArray(new Performable[0]));
    }

    public static SaveDiscountConfig withData(String capType, String maxCap, String currency, String roundingRule) {
        return Tasks.instrumented(SaveDiscountConfig.class, capType, maxCap, currency, roundingRule);
    }

    public static SaveDiscountConfigBuilder withCapType(String capType) {
        return new SaveDiscountConfigBuilder(capType);
    }

    public static class SaveDiscountConfigBuilder {
        private final String capType;
        private String maxCap = "0";
        private String currency = "USD";
        private String roundingRule = "";

        private SaveDiscountConfigBuilder(String capType) {
            this.capType = capType;
        }

        public SaveDiscountConfigBuilder maxCap(String maxCap) {
            this.maxCap = maxCap;
            return this;
        }

        public SaveDiscountConfigBuilder currency(String currency) {
            this.currency = currency;
            return this;
        }

        public SaveDiscountConfigBuilder roundingRule(String roundingRule) {
            this.roundingRule = roundingRule;
            return this;
        }

        public SaveDiscountConfig build() {
            return Tasks.instrumented(SaveDiscountConfig.class, capType, maxCap, currency, roundingRule);
        }
    }
}
