package org.prueba.hooks;

import io.cucumber.java.Before;
import org.prueba.util.TestData;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class TestSetupHook {

    private static volatile boolean dataSetupComplete = false;
    private static final String API_BASE = "http://localhost:8081/api/v1";
    private static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    private static final String STORE_ADMIN_ROLE_ID = "fa94e179-670c-484a-a8ae-5e55a400b724";
    private static final String STORE_USER_ROLE_ID = "8c23eacb-dbbd-4f31-9613-af9cda1d4cce";

    @Before(order = 0)
    public void ensureTestData() {
        if (dataSetupComplete) return;
        dataSetupComplete = true;

        try {
            String token = login(TestData.SUPER_ADMIN_USER, TestData.SUPER_ADMIN_PASS);
            if (token == null) {
                System.err.println("[TestSetup] Could not login as admin — skipping data seeding");
                return;
            }

            String ecommerceId = ensureEcommerceExists(token);
            if (ecommerceId == null) {
                System.err.println("[TestSetup] Could not obtain ecommerce — skipping user seeding");
                return;
            }

            TestData.setTestEcommerceId(ecommerceId);

            ensureUserExists(token,
                    TestData.STORE_ADMIN_USER,
                    "store_admin@test.com",
                    TestData.STORE_ADMIN_PASS,
                    STORE_ADMIN_ROLE_ID,
                    ecommerceId);

            ensureUserExists(token,
                    TestData.STANDARD_USER,
                    TestData.STANDARD_USER_EMAIL,
                    TestData.STANDARD_USER_PASS,
                    STORE_USER_ROLE_ID,
                    ecommerceId);

            System.out.println("[TestSetup] Test data seeding completed successfully");
        } catch (Exception e) {
            System.err.println("[TestSetup] Warning — data seeding failed: " + e.getMessage());
        }
    }

    private String login(String username, String password) throws Exception {
        String body = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", username, password);
        HttpResponse<String> resp = post("/auth/login", body, null);
        if (resp.statusCode() == 200) {
            return extractJsonString(resp.body(), "token");
        }
        return null;
    }

    private String ensureEcommerceExists(String token) throws Exception {
        // Try to find existing ecommerce first
        HttpResponse<String> listResp = get("/ecommerces?page=0&size=50", token);
        if (listResp.statusCode() == 200) {
            String uid = extractFirstContentUid(listResp.body());
            if (uid != null) {
                System.out.println("[TestSetup] Using existing ecommerce: " + uid);
                return uid;
            }
        }

        // Create a new ecommerce
        String body = "{\"name\":\"Test Store E2E\",\"slug\":\"test-store-e2e\"}";
        HttpResponse<String> createResp = post("/ecommerces", body, token);
        if (createResp.statusCode() == 201 || createResp.statusCode() == 200) {
            String uid = extractJsonString(createResp.body(), "uid");
            System.out.println("[TestSetup] Created ecommerce: " + uid);
            return uid;
        }

        // If creation failed (duplicate slug), try listing again
        listResp = get("/ecommerces?page=0&size=50", token);
        if (listResp.statusCode() == 200) {
            return extractFirstContentUid(listResp.body());
        }
        return null;
    }

    private void ensureUserExists(String token, String username, String email,
                                   String password, String roleId, String ecommerceId) throws Exception {
        String body = String.format(
                "{\"username\":\"%s\",\"email\":\"%s\",\"password\":\"%s\",\"roleId\":\"%s\",\"ecommerceId\":\"%s\"}",
                username, email, password, roleId, ecommerceId);
        HttpResponse<String> resp = post("/users", body, token);
        if (resp.statusCode() == 201 || resp.statusCode() == 200) {
            System.out.println("[TestSetup] Created user: " + username);
        } else {
            System.out.println("[TestSetup] User '" + username + "' likely already exists (HTTP " + resp.statusCode() + ")");
        }
    }

    // ── HTTP helpers ──

    private HttpResponse<String> post(String path, String body, String token) throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(API_BASE + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body));
        if (token != null) {
            builder.header("Authorization", "Bearer " + token);
        }
        return HTTP_CLIENT.send(builder.build(), HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> get(String path, String token) throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(API_BASE + path))
                .GET();
        if (token != null) {
            builder.header("Authorization", "Bearer " + token);
        }
        return HTTP_CLIENT.send(builder.build(), HttpResponse.BodyHandlers.ofString());
    }

    // ── Simple JSON helpers (no external dependency) ──

    private String extractJsonString(String json, String field) {
        String pattern = "\"" + field + "\":\"";
        int start = json.indexOf(pattern);
        if (start < 0) return null;
        start += pattern.length();
        int end = json.indexOf("\"", start);
        if (end < 0) return null;
        return json.substring(start, end);
    }

    private String extractFirstContentUid(String json) {
        int contentStart = json.indexOf("\"content\":[");
        if (contentStart < 0) return null;
        int bracketPos = json.indexOf("[", contentStart);
        if (bracketPos < 0) return null;
        // Check if content array is empty
        int afterBracket = bracketPos + 1;
        String rest = json.substring(afterBracket).trim();
        if (rest.startsWith("]")) return null;
        return extractJsonString(rest, "uid");
    }
}
