package com.demoblaze.questions;

import com.demoblaze.ui.HomePageUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

/**
 * Question: Verifica que la lista de productos no está vacía
 * (útil para validar que el filtro de categoría cargó resultados).
 * <p>
 * Uso:
 * <pre>
 *   actor.attemptsTo(
 *     Ensure.that(TheProductList.isNotEmpty()).isTrue()
 *   );
 * </pre>
 */
public class TheProductList implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            return !BrowseTheWeb.as(actor)
                                .findAll(HomePageUI.PRODUCT_CARDS)
                                .isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /** Retorna una Question que verifica si hay productos en la lista. */
    public static TheProductList isNotEmpty() {
        return new TheProductList();
    }
}

