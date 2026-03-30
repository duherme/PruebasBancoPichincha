package com.demoblaze.questions;

import com.demoblaze.ui.HomePageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Question: Obtiene el texto del nombre de usuario en el navbar de DemoBlaze.
 *
 * <p>Ofrece dos variantes según el caso de uso:</p>
 * <ul>
 *   <li>{@link #displayed()} – espera hasta {@value #WAIT_SECONDS}s a que el
 *       elemento sea visible (caso <b>positivo</b>: login exitoso).</li>
 *   <li>{@link #ifPresent()} – no espera; retorna {@code ""} si el elemento
 *       no está en el DOM (caso <b>negativo</b>: login fallido).</li>
 * </ul>
 */
public class TheWelcomeMessage implements Question<String> {

    private static final int WAIT_SECONDS = 10;

    private final int timeoutSeconds;

    private TheWelcomeMessage(int timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
    }

    @Override
    public String answeredBy(Actor actor) {
        try {
            if (timeoutSeconds > 0) {
                // Espera explícita: lanza TimeoutException si el elemento
                // no aparece → la capturamos y retornamos "" para el caso negativo
                // cuando se llama desde ifPresent() (timeout = 0 → no entra aquí).
                actor.attemptsTo(
                        WaitUntil.the(HomePageUI.LOGGED_IN_USERNAME, isVisible())
                                 .forNoMoreThan(timeoutSeconds).seconds()
                );
            }
            return Text.of(HomePageUI.LOGGED_IN_USERNAME).answeredBy(actor);
        } catch (Exception e) {
            // El elemento no apareció: login fallido o elemento ausente.
            return "";
        }
    }

    // ── Métodos de fábrica ────────────────────────────────────────────────────

    /**
     * Caso <b>positivo</b> (login exitoso): espera hasta 10 s a que el nombre
     * de usuario sea visible antes de leerlo.
     */
    public static TheWelcomeMessage displayed() {
        return new TheWelcomeMessage(WAIT_SECONDS);
    }

    /**
     * Caso <b>negativo</b> (login fallido): no espera; retorna {@code ""}
     * si el elemento no está presente, sin lanzar excepción.
     */
    public static TheWelcomeMessage ifPresent() {
        return new TheWelcomeMessage(0);
    }
}
