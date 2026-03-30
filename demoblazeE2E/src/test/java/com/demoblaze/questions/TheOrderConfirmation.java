package com.demoblaze.questions;

import com.demoblaze.ui.ConfirmationUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/**
 * Question: Obtiene el título del diálogo de confirmación de compra
 * (SweetAlert) que aparece tras completar un pedido en DemoBlaze.
 * <p>
 * Uso:
 * <pre>
 *   actor.attemptsTo(
 *     Ensure.that(TheOrderConfirmation.title())
 *           .isEqualToIgnoringCase("Thank you for your purchase!")
 *   );
 * </pre>
 */
public class TheOrderConfirmation implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(ConfirmationUI.CONFIRMATION_TITLE).answeredBy(actor);
    }

    /** Retorna el título del diálogo de confirmación. */
    public static TheOrderConfirmation title() {
        return new TheOrderConfirmation();
    }

    /** Retorna los detalles del pedido confirmado. */
    public static Question<String> details() {
        return actor -> Text.of(ConfirmationUI.CONFIRMATION_DETAILS).answeredBy(actor);
    }
}

