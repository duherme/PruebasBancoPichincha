package com.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapa de elementos del diálogo de confirmación (SweetAlert)
 * que aparece tras completar una compra en DemoBlaze.
 */
public class ConfirmationUI {

    public static final Target CONFIRMATION_DIALOG =
            Target.the("diálogo de confirmación de compra")
                  .locatedBy(".sweet-alert");

    public static final Target CONFIRMATION_TITLE =
            Target.the("título de confirmación")
                  .locatedBy(".sweet-alert h2");

    public static final Target CONFIRMATION_DETAILS =
            Target.the("detalle de la confirmación")
                  .locatedBy(".sweet-alert p.lead.text-muted");

    public static final Target OK_BUTTON =
            Target.the("botón OK de confirmación")
                  .locatedBy(".sweet-alert button.confirm");
}

