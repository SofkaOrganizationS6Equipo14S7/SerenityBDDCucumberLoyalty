package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target USERNAME_INPUT = Target.the("campo usuario")
            .locatedBy("css:#username");

    public static final Target PASSWORD_INPUT = Target.the("campo contraseña")
            .locatedBy("css:#password");

    public static final Target LOGIN_BUTTON = Target.the("botón Sign In")
            .locatedBy("css:button[type='submit']");

    public static final Target ERROR_MESSAGE = Target.the("mensaje de error login")
            .locatedBy("css:p.text-rose-600");
}
