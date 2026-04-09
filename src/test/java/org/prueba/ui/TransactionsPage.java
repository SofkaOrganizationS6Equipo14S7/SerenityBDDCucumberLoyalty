package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class TransactionsPage {

    public static final Target HEADING = Target.the("título Transactions")
            .locatedBy("//h1[contains(text(),'Transactions')]");

    public static final Target SEARCH_INPUT = Target.the("campo buscar transacciones")
            .locatedBy("css:input[placeholder='Search by Order ID...']");

    public static final Target EXPORT_CSV_BUTTON = Target.the("botón Export CSV")
            .locatedBy("//button[contains(.,'Export CSV')]");

    public static final Target TABLE_ROWS = Target.the("filas tabla transacciones")
            .locatedBy("css:tbody tr");

    public static final Target ENTRIES_COUNT = Target.the("contador de entradas")
            .locatedBy("//span[contains(text(),'entries')]");

    public static final Target TRANSACTION_ID_CELL = Target.the("celda Transaction ID")
            .locatedBy("css:tbody tr td span.font-mono");

    public static final Target DISCOUNT_CELL = Target.the("celda descuento")
            .locatedBy("css:tbody tr td.text-emerald-600,tbody tr td span.text-emerald-600");
}
