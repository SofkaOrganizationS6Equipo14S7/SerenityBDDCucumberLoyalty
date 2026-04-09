package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class DashboardPage {

    public static final Target DASHBOARD_HEADING = Target.the("título dashboard")
            .locatedBy("//h1[contains(text(),'Dashboard')]");

    public static final Target SIGN_OUT_BUTTON = Target.the("botón sign out")
            .locatedBy("//button[contains(text(),'Sign out')]");

    public static final Target USER_MENU_BUTTON = Target.the("botón menú usuario")
            .locatedBy("//button[.//span[text()='Open user menu']]");

    public static final Target USERS_NAV = Target.the("enlace navegación Users")
            .locatedBy("css:a[href='/users']");

    public static final Target STORES_NAV = Target.the("enlace navegación Stores")
            .locatedBy("css:a[href='/stores']");

    public static final Target DISCOUNTS_NAV = Target.the("enlace navegación Discounts")
            .locatedBy("css:a[href='/discounts']");

    public static final Target TRANSACTIONS_NAV = Target.the("enlace navegación Transactions")
            .locatedBy("css:a[href='/transactions']");

    public static final Target AUDIT_NAV = Target.the("enlace navegación Audit Log")
            .locatedBy("css:a[href='/audit']");

    public static final Target SETTINGS_NAV = Target.the("enlace navegación Settings")
            .locatedBy("css:a[href='/settings']");
}
