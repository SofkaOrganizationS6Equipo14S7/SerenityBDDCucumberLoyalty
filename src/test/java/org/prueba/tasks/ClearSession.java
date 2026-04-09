package org.prueba.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class ClearSession implements Task {

    @Step("{0} limpia la sesión del navegador")
    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            WebDriver driver = BrowseTheWeb.as(actor).getDriver();
            driver.manage().deleteAllCookies();
            if (driver instanceof JavascriptExecutor) {
                ((JavascriptExecutor) driver).executeScript(
                        "try { localStorage.clear(); sessionStorage.clear(); } catch(e) {}");
            }
        } catch (Exception ignored) {
        }
    }

    public static ClearSession beforeLogin() {
        return Tasks.instrumented(ClearSession.class);
    }
}
