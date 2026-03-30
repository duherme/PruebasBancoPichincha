package com.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapa de elementos del modal de realizar pedido (Place Order) en DemoBlaze.
 */
public class OrderModalUI {

    public static final Target ORDER_MODAL =
            Target.the("modal de pedido")
                  .locatedBy("#orderModal");

    public static final Target NAME_FIELD =
            Target.the("campo nombre del comprador")
                  .locatedBy("#name");

    public static final Target COUNTRY_FIELD =
            Target.the("campo país")
                  .locatedBy("#country");

    public static final Target CITY_FIELD =
            Target.the("campo ciudad")
                  .locatedBy("#city");

    public static final Target CREDIT_CARD_FIELD =
            Target.the("campo tarjeta de crédito")
                  .locatedBy("#card");

    public static final Target MONTH_FIELD =
            Target.the("campo mes de expiración")
                  .locatedBy("#month");

    public static final Target YEAR_FIELD =
            Target.the("campo año de expiración")
                  .locatedBy("#year");

    public static final Target PURCHASE_BUTTON =
            Target.the("botón de compra (Purchase)")
                  .locatedBy("//button[text()='Purchase']");

    public static final Target CLOSE_MODAL_BUTTON =
            Target.the("botón de cerrar modal de pedido")
                  .locatedBy("#orderModal .btn-secondary");
}

