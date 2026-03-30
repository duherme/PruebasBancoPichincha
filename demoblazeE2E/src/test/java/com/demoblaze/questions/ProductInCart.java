package com.demoblaze.questions;

import com.demoblaze.ui.CartUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

/**
 * Question: Verifica si un producto específico se encuentra en el carrito.
 * <p>
 * Uso:
 * <pre>
 *   actor.attemptsTo(
 *     Ensure.that(ProductInCart.named("Samsung galaxy s6")).isTrue()
 *   );
 * </pre>
 */
public class ProductInCart implements Question<Boolean> {

    private final String productName;

    public ProductInCart(String productName) {
        this.productName = productName;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            return !BrowseTheWeb.as(actor)
                                .findAll(CartUI.cartItemNamed(productName))
                                .isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /** Método de fábrica expresivo. */
    public static ProductInCart named(String productName) {
        return new ProductInCart(productName);
    }
}

