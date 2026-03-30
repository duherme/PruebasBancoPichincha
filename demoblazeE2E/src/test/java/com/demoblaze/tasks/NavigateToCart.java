package com.demoblaze.tasks;

import com.demoblaze.ui.CartUI;
import com.demoblaze.ui.HomePageUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Task: Navegar al carrito de compras desde cualquier página.
 * <p>
 * Uso:
 * <pre>
 *   actor.attemptsTo(NavigateToCart.page());
 * </pre>
 */
public class NavigateToCart implements Task {

    @Step("{0} navega al carrito de compras")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePageUI.CART_BUTTON),
                WaitUntil.the(CartUI.PLACE_ORDER_BUTTON, isVisible())
                         .forNoMoreThan(10).seconds()
        );
    }

    /** Método de fábrica expresivo. */
    public static NavigateToCart page() {
        return Tasks.instrumented(NavigateToCart.class);
    }
}

