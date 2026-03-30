package com.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapa de elementos de la página de detalle de un producto en DemoBlaze.
 */
public class ProductDetailUI {

    public static final Target PRODUCT_NAME =
            Target.the("nombre del producto")
                  .locatedBy(".name");

    public static final Target PRODUCT_PRICE =
            Target.the("precio del producto")
                  .locatedBy(".price-container");

    public static final Target PRODUCT_DESCRIPTION =
            Target.the("descripción del producto")
                  .locatedBy("#more-information p");

    public static final Target ADD_TO_CART_BUTTON =
            Target.the("botón agregar al carrito")
                  .locatedBy("//a[contains(@onclick,'addToCart') or contains(text(),'Add to cart')]");
}

