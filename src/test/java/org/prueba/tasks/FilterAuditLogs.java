package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.AuditPage;

import java.util.ArrayList;
import java.util.List;

public class FilterAuditLogs implements Task {

    private final String entityFilter;
    private final String storeFilter;

    public FilterAuditLogs(String entityFilter, String storeFilter) {
        this.entityFilter = entityFilter;
        this.storeFilter = storeFilter;
    }

    @Step("{0} filtra audit logs por entidad=#entityFilter tienda=#storeFilter")
    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Performable> steps = new ArrayList<>();
        steps.add(WaitForElement.toBeVisible(AuditPage.HEADING));

        if (entityFilter != null && !entityFilter.isEmpty()) {
            steps.add(SelectFromOptions.byValue(entityFilter).from(AuditPage.ENTITY_FILTER));
        }
        if (storeFilter != null && !storeFilter.isEmpty()) {
            steps.add(SelectFromOptions.byValue(storeFilter).from(AuditPage.STORE_FILTER));
        }

        actor.attemptsTo(steps.toArray(new Performable[0]));
    }

    public static FilterAuditLogs withFilters(String entityFilter, String storeFilter) {
        return Tasks.instrumented(FilterAuditLogs.class, entityFilter, storeFilter);
    }

    public static FilterAuditLogsBuilder byEntity(String entityFilter) {
        return new FilterAuditLogsBuilder(entityFilter);
    }

    public static class FilterAuditLogsBuilder {
        private final String entityFilter;
        private String storeFilter = "";

        private FilterAuditLogsBuilder(String entityFilter) {
            this.entityFilter = entityFilter;
        }

        public FilterAuditLogsBuilder andStore(String storeFilter) {
            this.storeFilter = storeFilter;
            return this;
        }

        public FilterAuditLogs build() {
            return Tasks.instrumented(FilterAuditLogs.class, entityFilter, storeFilter);
        }
    }
}
