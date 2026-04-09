package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CommonElements {

    public static final Target TOAST_SUCCESS = Target.the("toast éxito")
            .locatedBy("css:div[role='status']");

    public static final Target TOAST_ERROR = Target.the("toast error")
            .locatedBy("css:div[role='status']");

    public static final Target MODAL_DIALOG = Target.the("modal diálogo")
            .locatedBy("css:div[role='dialog']");

    public static final Target MODAL_CLOSE = Target.the("botón cerrar modal")
            .locatedBy("css:button[aria-label='Close']");
}
