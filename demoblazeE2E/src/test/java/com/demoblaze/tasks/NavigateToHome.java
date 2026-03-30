package com.demoblaze.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

/**
 * Task: Navegar a la página principal de DemoBlaze.
 * <p>
 * Uso:
 * <pre>
 *   actor.attemptsTo(NavigateToHome.page());
 * </pre>
 */
public class NavigateToHome implements Task {

    private static final String HOME_URL = "https://www.demoblaze.com/";

    @Step("{0} navega a la página principal de DemoBlaze")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(HOME_URL)
        );
    }

    /** Método de fábrica para una sintaxis más expresiva. */
    public static NavigateToHome page() {
        return Tasks.instrumented(NavigateToHome.class);
    }
}

