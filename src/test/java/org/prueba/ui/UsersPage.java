package org.prueba.ui;

import net.serenitybdd.screenplay.targets.Target;

public class UsersPage {

    public static final Target HEADING = Target.the("título Users")
            .locatedBy("//h1[contains(text(),'Users')]");

    public static final Target ADD_USER_BUTTON = Target.the("botón Add User")
            .locatedBy("//button[contains(.,'Add User')]");

    public static final Target SEARCH_INPUT = Target.the("campo buscar usuarios")
            .locatedBy("css:input[placeholder='Search users...']");

    public static final Target TABLE_ROWS = Target.the("filas tabla usuarios")
            .locatedBy("css:tbody tr");

    public static final Target EMPTY_STATE = Target.the("estado vacío usuarios")
            .locatedBy("//p[contains(text(),'No users found')]");

    public static final Target MODAL_NAME_INPUT = Target.the("campo Name en modal")
            .locatedBy("css:#name");

    public static final Target MODAL_EMAIL_INPUT = Target.the("campo Email en modal")
            .locatedBy("css:#email");

    public static final Target MODAL_PASSWORD_INPUT = Target.the("campo Password en modal")
            .locatedBy("css:#password");

    public static final Target MODAL_ROLE_SELECT = Target.the("selector Role en modal")
            .locatedBy("css:#role");

    public static final Target MODAL_STORE_SELECT = Target.the("selector Store en modal")
            .locatedBy("css:#store");

    public static final Target SEND_INVITE_BUTTON = Target.the("botón Send Invite")
            .locatedBy("//button[contains(text(),'Send Invite')]");

    public static final Target SAVE_CHANGES_BUTTON = Target.the("botón Save Changes en modal usuario")
            .locatedBy("//div[@role='dialog']//button[contains(text(),'Save Changes')]");

    public static final Target ACTIONS_MENU_BUTTON = Target.the("botón acciones usuario")
            .locatedBy("css:tbody tr button");

    public static final Target EDIT_BUTTON = Target.the("botón Edit")
            .locatedBy("//button[text()='Edit']");

    public static final Target DELETE_BUTTON = Target.the("botón Delete en menú")
            .locatedBy("//button[text()='Delete']");

    public static final Target CONFIRM_DELETE_BUTTON = Target.the("botón confirmar Delete")
            .locatedBy("//div[@role='dialog']//button[contains(text(),'Delete')]");

    public static final Target TOAST_MESSAGE = Target.the("toast mensaje")
            .locatedBy("css:div[role='status']");

    public static Target userRowByName(String username) {
        return Target.the("fila usuario " + username)
                .locatedBy("//tbody//tr[.//span[contains(text(),'" + username + "')]]");
    }

    public static Target actionsButtonForUser(String username) {
        return Target.the("acciones para " + username)
                .locatedBy("//tbody//tr[.//span[contains(text(),'" + username + "')]]//button");
    }
}
