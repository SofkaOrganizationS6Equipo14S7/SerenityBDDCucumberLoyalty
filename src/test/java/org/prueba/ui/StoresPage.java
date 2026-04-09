package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class StoresPage {

    public static final Target HEADING = Target.the("título Stores")
            .locatedBy("//h1[contains(text(),'Stores')]");

    public static final Target ADD_STORE_BUTTON = Target.the("botón Add Store")
            .locatedBy("//button[contains(.,'Add Store')]");

    public static final Target TABLE_ROWS = Target.the("filas tabla stores")
            .locatedBy("css:tbody tr");

    public static final Target EMPTY_STATE = Target.the("estado vacío stores")
            .locatedBy("//h3[contains(text(),'No stores yet')]");

    public static final Target MODAL_NAME_INPUT = Target.the("campo Name crear store")
            .locatedBy("css:#name");

    public static final Target MODAL_SLUG_INPUT = Target.the("campo Slug crear store")
            .locatedBy("css:#slug");

    public static final Target CREATE_BUTTON = Target.the("botón Create store")
            .locatedBy("//div[@role='dialog']//button[contains(text(),'Create')]");

    public static final Target API_KEYS_BUTTON = Target.the("botón API Keys en tabla")
            .locatedBy("//button[contains(.,'API Keys')]");

    public static final Target DISABLE_BUTTON = Target.the("botón Disable store")
            .locatedBy("//button[text()='Disable']");

    public static final Target ENABLE_BUTTON = Target.the("botón Enable store")
            .locatedBy("//button[text()='Enable']");

    public static Target storeRowByName(String name) {
        return Target.the("fila store " + name)
                .locatedBy("//tbody//tr[.//td[contains(text(),'" + name + "')]]");
    }

    public static Target apiKeysButtonForStore(String name) {
        return Target.the("API Keys para " + name)
                .locatedBy("//tbody//tr[.//td[contains(text(),'" + name + "')]]//button[contains(.,'API Keys')]");
    }
}
