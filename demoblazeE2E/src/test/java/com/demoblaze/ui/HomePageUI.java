package com.demoblaze.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapa de elementos de la página principal (Home) de DemoBlaze.
 * Centraliza todos los selectores para facilitar el mantenimiento.
 */
public class HomePageUI {

    // ── Barra de navegación ───────────────────────────────────────────────
    public static final Target NAVBAR_BRAND =
            Target.the("marca de la barra de navegación")
                  .locatedBy(".navbar-brand");

    public static final Target LOGIN_BUTTON =
            Target.the("botón de Login")
                  .locatedBy("#login2");

    public static final Target SIGNUP_BUTTON =
            Target.the("botón de Registro")
                  .locatedBy("#signin2");

    public static final Target CART_BUTTON =
            Target.the("botón del Carrito")
                  .locatedBy("#cartur");

    public static final Target LOGGED_IN_USERNAME =
            Target.the("nombre de usuario logueado")
                  .locatedBy("#nameofuser");

    // ── Listado de productos ──────────────────────────────────────────────
    public static final Target PRODUCTS_LIST =
            Target.the("lista de productos")
                  .locatedBy("#tbodyid");

    public static final Target PRODUCT_CARDS =
            Target.the("tarjetas de productos")
                  .locatedBy("#tbodyid .card-title a");

    // ── Categorías ───────────────────────────────────────────────────────
    public static final Target CATEGORY_ALL =
            Target.the("categoría Todos")
                  .locatedBy("#cat");

    public static final Target CATEGORY_PHONES =
            Target.the("categoría Teléfonos")
                  .locatedBy("#Phones");

    public static final Target CATEGORY_LAPTOPS =
            Target.the("categoría Laptops")
                  .locatedBy("#Laptops");

    public static final Target CATEGORY_MONITORS =
            Target.the("categoría Monitores")
                  .locatedBy("#Monitors");

    // ── Métodos de selección dinámica ─────────────────────────────────────
    /**
     * Retorna el Target del enlace de un producto según su nombre visible.
     *
     * @param name nombre exacto del producto tal como aparece en la tarjeta
     */
    public static Target productNamed(String name) {
        return Target.the("producto '" + name + "'")
                     .locatedBy("//h4[@class='card-title']/a[text()='" + name + "']");
    }

    /**
     * Retorna el Target de un enlace de categoría por su texto.
     *
     * @param categoryName nombre de la categoría (Phones | Laptops | Monitors)
     */
    public static Target categoryNamed(String categoryName) {
        return Target.the("categoría '" + categoryName + "'")
                     .locatedBy("//a[@id='" + categoryName + "']");
    }
}

