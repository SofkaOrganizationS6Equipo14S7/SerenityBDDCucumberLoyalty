package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class SettingsPage {

    public static final Target HEADING = Target.the("título Settings")
            .locatedBy("//h1[contains(text(),'Settings')]");

    public static final Target USERNAME_INPUT = Target.the("campo Username perfil")
            .locatedBy("css:#username");

    public static final Target EMAIL_INPUT = Target.the("campo Email perfil")
            .locatedBy("css:#email");

    public static final Target SAVE_PROFILE_BUTTON = Target.the("botón Save Changes perfil")
            .locatedBy("//form[.//input[@id='email']]//button[contains(.,'Save Changes')]");

    public static final Target CURRENT_PASSWORD = Target.the("campo Current Password")
            .locatedBy("css:#current-password");

    public static final Target NEW_PASSWORD = Target.the("campo New Password")
            .locatedBy("css:#new-password");

    public static final Target CONFIRM_PASSWORD = Target.the("campo Confirm Password")
            .locatedBy("css:#confirm-password");

    public static final Target CHANGE_PASSWORD_BUTTON = Target.the("botón Change Password")
            .locatedBy("//button[contains(.,'Change Password')]");

    public static final Target DISCOUNT_CONFIG_HEADING = Target.the("título Discount Configuration")
            .locatedBy("//h2[contains(text(),'Discount Configuration')]");

    public static final Target CAP_TYPE_SELECT = Target.the("selector Cap Type")
            .locatedBy("css:#cap-type");

    public static final Target MAX_CAP_INPUT = Target.the("campo Max Percentage/Amount")
            .locatedBy("css:#max-percentage,#max-amount");

    public static final Target CURRENCY_INPUT = Target.the("campo Currency")
            .locatedBy("css:#currency");

    public static final Target ROUNDING_RULE_SELECT = Target.the("selector Rounding Rule")
            .locatedBy("css:#rounding-rule");

    public static final Target SAVE_CONFIG_BUTTON = Target.the("botón Save Configuration")
            .locatedBy("//button[contains(.,'Save Configuration')]");
}
