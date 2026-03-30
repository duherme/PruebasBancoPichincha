package com.demoblaze.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

/**
 * Interacción personalizada que acepta una alerta JavaScript (window.alert).
 * <p>
 * En DemoBlaze, al agregar un producto al carrito aparece un alert nativo
 * de JavaScript que debe ser aceptado para continuar el flujo.
 */
public class AcceptAlert implements Task {

    private static final int WAIT_MS = 800;

    @Step("{0} acepta la alerta JavaScript emergente")
    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(WAIT_MS);
            BrowseTheWeb.as(actor)
                        .getDriver()
                        .switchTo()
                        .alert()
                        .accept();
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            // No hay alerta presente — se ignora de forma segura
        }
    }

    /** Método de fábrica expresivo para usar en los Tasks. */
    public static AcceptAlert whenItAppears() {
        return Tasks.instrumented(AcceptAlert.class);
    }
}

