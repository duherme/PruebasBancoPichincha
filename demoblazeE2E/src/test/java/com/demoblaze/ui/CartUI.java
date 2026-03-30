package com.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapa de elementos de la página del carrito de compras de DemoBlaze.
 */
public class CartUI {

    public static final Target CART_ITEMS =
            Target.the("filas del carrito")
                  .locatedBy("#tbodyid tr");

    public static final Target CART_TOTAL =
            Target.the("total del carrito")
                  .locatedBy("#totalp");

    public static final Target PLACE_ORDER_BUTTON =
            Target.the("botón realizar pedido")
                  .locatedBy("//button[text()='Place Order']");

    public static final Target DELETE_ITEM_BUTTON =
            Target.the("botón eliminar ítem del carrito")
                  .locatedBy("//a[text()='Delete']");

    /**
     * Target dinámico: fila del carrito que contiene el nombre del producto.
     *
     * @param productName nombre exacto del producto
     */
    public static Target cartItemNamed(String productName) {
        return Target.the("ítem del carrito: " + productName)
                     .locatedBy("//td[text()='" + productName + "']");
    }
}

