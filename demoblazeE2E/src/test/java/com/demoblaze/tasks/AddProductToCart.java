package com.demoblaze.tasks;

import com.demoblaze.interactions.AcceptAlert;
import com.demoblaze.ui.HomePageUI;
import com.demoblaze.ui.ProductDetailUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Task: Agregar un producto al carrito desde la página principal.
 * <p>
 * Flujo:
 * 1. Espera que la lista de productos sea visible.
 * 2. Hace clic en el producto por su nombre.
 * 3. En la página de detalle, hace clic en "Add to cart".
 * 4. Acepta el alert de JavaScript de confirmación.
 * <p>
 * Uso:
 * <pre>
 *   actor.attemptsTo(AddProductToCart.called("Samsung galaxy s6"));
 * </pre>
 */
public class AddProductToCart implements Task {

    private final String productName;

    public AddProductToCart(String productName) {
        this.productName = productName;
    }

    @Step("{0} agrega el producto '#productName' al carrito")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePageUI.PRODUCTS_LIST, isVisible())
                         .forNoMoreThan(10).seconds(),
                Click.on(HomePageUI.productNamed(productName)),
                WaitUntil.the(ProductDetailUI.ADD_TO_CART_BUTTON, isVisible())
                         .forNoMoreThan(10).seconds(),
                Click.on(ProductDetailUI.ADD_TO_CART_BUTTON),
                AcceptAlert.whenItAppears()
        );
    }

    /** Método de fábrica expresivo. */
    public static AddProductToCart called(String productName) {
        return Tasks.instrumented(AddProductToCart.class, productName);
    }
}

