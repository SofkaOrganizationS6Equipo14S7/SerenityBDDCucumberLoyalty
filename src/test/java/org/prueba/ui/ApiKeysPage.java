package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class ApiKeysPage {

    public static final Target MODAL_TITLE = Target.the("título modal API Keys")
            .locatedBy("//h2[@id='modal-title' and contains(text(),'API Keys')]");

    public static final Target GENERATE_KEY_BUTTON = Target.the("botón Generate API Key")
            .locatedBy("//button[contains(.,'Generate API Key')]");

    public static final Target NEW_KEY_WARNING = Target.the("banner nueva clave generada")
            .locatedBy("//p[contains(text(),\"Save this key\")]");

    public static final Target NEW_KEY_VALUE = Target.the("valor nueva clave")
            .locatedBy("css:div.rounded-lg.bg-amber-50 code");

    public static final Target KEY_ITEMS = Target.the("elementos de API keys")
            .locatedBy("css:div.space-y-2 > div.flex.items-center");

    public static final Target KEY_MASKED_VALUE = Target.the("clave enmascarada")
            .locatedBy("css:span.font-mono");

    public static final Target NO_KEYS_MESSAGE = Target.the("mensaje sin claves")
            .locatedBy("//p[contains(text(),'No API Keys')]");

    public static final Target API_KEYS_BUTTON = Target.the("botón API Keys en tabla stores")
            .locatedBy("//button[contains(.,'API Keys')]");
}
