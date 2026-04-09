package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class AuditPage {

    public static final Target HEADING = Target.the("título Audit Log")
            .locatedBy("//h1[contains(text(),'Audit Log')]");

    public static final Target STORE_FILTER = Target.the("filtro store auditoria")
            .locatedBy("(//div[contains(@class,'flex-wrap')]//select)[1]");

    public static final Target ENTITY_FILTER = Target.the("filtro entity auditoria")
            .locatedBy("(//div[contains(@class,'flex-wrap')]//select)[2]");

    public static final Target TABLE_ROWS = Target.the("filas tabla audit")
            .locatedBy("css:tbody tr");

    public static final Target EMPTY_STATE = Target.the("estado vacío audit")
            .locatedBy("//h3[contains(text(),'No audit logs found')]");

    public static final Target AUDIT_USER_CELL = Target.the("celda usuario audit")
            .locatedBy("css:tbody tr td span.font-mono");

    public static final Target AUDIT_ACTION_BADGE = Target.the("badge acción audit")
            .locatedBy("css:tbody tr td span");
}
