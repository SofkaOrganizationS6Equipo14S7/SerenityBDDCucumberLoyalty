package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.prueba.interactions.WaitForElement;
import org.prueba.ui.ApiKeysPage;
import org.prueba.ui.StoresPage;
import org.prueba.util.TestData;

public class OpenApiKeysModal implements Task {

    private final String storeName;

    public OpenApiKeysModal(String storeName) {
        this.storeName = storeName;
    }

    @Step("{0} abre el modal de API Keys para #storeName")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitForElement.toBeVisible(StoresPage.apiKeysButtonForStore(storeName)),
                Click.on(StoresPage.apiKeysButtonForStore(storeName)),
                WaitForElement.toBeVisible(ApiKeysPage.MODAL_TITLE)
                        .forNoMoreThan(TestData.LONG_WAIT_SECONDS)
        );
    }

    public static OpenApiKeysModal forStore(String storeName) {
        return Tasks.instrumented(OpenApiKeysModal.class, storeName);
    }
}
