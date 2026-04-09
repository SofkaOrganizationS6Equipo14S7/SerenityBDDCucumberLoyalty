package org.prueba.util;

import java.util.Map;

public final class TestData {

    public static final String BASE_URL = "http://localhost:3000";
    public static final String DASHBOARD_PATH = "/dashboard";

    public static final String SUPER_ADMIN_USER = "admin";
    public static final String SUPER_ADMIN_PASS = "admin123";

    public static final String STORE_ADMIN_USER = "store_admin";
    public static final String STORE_ADMIN_PASS = "StoreAdmin123!";

    public static final String STANDARD_USER = "usr.std";
    public static final String STANDARD_USER_PASS = "UserPass12345!";
    public static final String STANDARD_USER_EMAIL = "std@tiendaX.com";

    public static final String STORE_USER_ROLE = "STORE_USER";
    public static final String STORE_ADMIN_ROLE = "STORE_ADMIN";
    public static final String SUPER_ADMIN_ROLE = "SUPER_ADMIN";

    public static final int DEFAULT_WAIT_SECONDS = 10;
    public static final int LONG_WAIT_SECONDS = 15;
    public static final int SHORT_WAIT_SECONDS = 5;

    private static final Map<String, String[]> CREDENTIALS = Map.ofEntries(
            Map.entry("Super Admin", new String[]{SUPER_ADMIN_USER, SUPER_ADMIN_PASS}),
            Map.entry("SUPER_ADMIN", new String[]{SUPER_ADMIN_USER, SUPER_ADMIN_PASS}),
            Map.entry("STORE_ADMIN", new String[]{STORE_ADMIN_USER, STORE_ADMIN_PASS}),
            Map.entry("STORE_USER", new String[]{STANDARD_USER, STANDARD_USER_PASS}),
            Map.entry("usuario LOYALTY con transacciones", new String[]{SUPER_ADMIN_USER, SUPER_ADMIN_PASS}),
            Map.entry("usuario LOYALTY sin transacciones", new String[]{SUPER_ADMIN_USER, SUPER_ADMIN_PASS})
    );

    private static final Map<String, String> TOPE_TO_MAX_CAP = Map.of(
            "válido", "50",
            "cero", "0",
            "negativo", "-10"
    );

    public static String usernameForRole(String role) {
        String[] creds = CREDENTIALS.get(role);
        if (creds == null) {
            throw new IllegalArgumentException("Rol desconocido: " + role);
        }
        return creds[0];
    }

    public static String passwordForRole(String role) {
        String[] creds = CREDENTIALS.get(role);
        if (creds == null) {
            throw new IllegalArgumentException("Rol desconocido: " + role);
        }
        return creds[1];
    }

    public static String maxCapForTope(String tope) {
        return TOPE_TO_MAX_CAP.getOrDefault(tope, "50");
    }


    private static volatile String testEcommerceId;

    public static void setTestEcommerceId(String id) {
        testEcommerceId = id;
    }

    public static String getTestEcommerceId() {
        return testEcommerceId;
    }

    private TestData() {
    }
}
