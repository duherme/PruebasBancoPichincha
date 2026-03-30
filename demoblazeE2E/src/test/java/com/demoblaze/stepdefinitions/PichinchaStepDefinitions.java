package com.demoblaze.stepdefinitions;

import com.demoblaze.questions.ProductInCart;
import com.demoblaze.questions.TheOrderConfirmation;
import com.demoblaze.tasks.AddProductToCart;
import com.demoblaze.tasks.NavigateToCart;
import com.demoblaze.tasks.NavigateToHome;
import com.demoblaze.ui.CartUI;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import java.util.List;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Definición de pasos para el flujo E2E de Pruebas Pichincha.
 * <p>
 * Reutiliza las Tasks y Questions existentes del proyecto:
 * {@link AddProductToCart}, {@link NavigateToCart}, {@link NavigateToHome},
 * {@link ProductInCart} y {@link TheOrderConfirmation}.
 * <p>
 * Nuevos pasos añadidos:
 * <ul>
 *   <li>Agregar múltiples productos al carrito con retorno al home entre cada uno.</li>
 *   <li>Navegar al carrito de compras como paso independiente.</li>
 *   <li>Verificar que un producto está en el carrito sin volver a navegar.</li>
 *   <li>Verificar que el total del carrito es mayor a cero.</li>
 *   <li>Verificar nombre del comprador en la confirmación.</li>
 *   <li>Verificar que la confirmación incluye un identificador de orden.</li>
 *   <li>Verificar que la confirmación muestra el monto total.</li>
 * </ul>
 */
public class PichinchaStepDefinitions {

    // ── When / Cuando ─────────────────────────────────────────────────────────

    /**
     * Agrega una lista de productos al carrito en orden.
     * Entre cada producto vuelve al home para que {@link AddProductToCart}
     * pueda localizar la lista de productos correctamente.
     *
     * <pre>
     * Cuando el cliente agrega los siguientes productos al carrito:
     *   | Samsung galaxy s6 |
     *   | Nokia lumia 1520  |
     * </pre>
     */
    @Cuando("el cliente agrega los siguientes productos al carrito:")
    public void elClienteAgregaLosProductos(DataTable dataTable) {
        List<String> products = dataTable.asList();
        for (int i = 0; i < products.size(); i++) {
            theActorInTheSpotlight().attemptsTo(
                    AddProductToCart.called(products.get(i))
            );
            // Volver al home antes del siguiente producto (excepto en el último)
            if (i < products.size() - 1) {
                theActorInTheSpotlight().attemptsTo(NavigateToHome.page());
            }
        }
    }

    /**
     * Navega al carrito de compras como paso explícito e independiente.
     * Permite separar la acción de ir al carrito de la verificación de su contenido.
     */
    @Cuando("el cliente navega al carrito de compras")
    public void elClienteNavegaAlCarrito() {
        theActorInTheSpotlight().attemptsTo(NavigateToCart.page());
    }

    // ── Then / Entonces ───────────────────────────────────────────────────────

    /**
     * Verifica que el carrito contiene el producto indicado.
     * Espera hasta 15 s a que los ítems del carrito se carguen vía AJAX
     * (DemoBlaze llena la tabla #tbodyid de forma asíncrona) antes de
     * buscar la fila del producto específico.
     * A diferencia del paso existente en {@link ShoppingStepDefinitions},
     * este NO navega al carrito (ya se hizo en un paso previo).
     */
    @Entonces("el carrito debería mostrar el producto {string}")
    public void elCarritoDeberiaMostrarElProducto(String productName) {
        // Esperar a que al menos una fila de la tabla del carrito sea visible
        // (la tabla se llena mediante una llamada AJAX después de cargar la página)
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CartUI.CART_ITEMS, isVisible())
                         .forNoMoreThan(15).seconds()
        );
        Boolean inCart = theActorInTheSpotlight().asksFor(ProductInCart.named(productName));
        assertThat(inCart)
                .as("El producto '%s' debería encontrarse en el carrito", productName)
                .isTrue();
    }

    /**
     * Verifica que el total del carrito (#totalp) es un número mayor a cero,
     * lo que confirma que los productos agregados tienen precio registrado.
     */
    @Entonces("el total del carrito debería ser mayor a cero")
    public void elTotalDelCarritoDeberiaMayorCero() {
        String totalText = Text.of(CartUI.CART_TOTAL)
                               .answeredBy(theActorInTheSpotlight())
                               .trim();
        double total = 0;
        try {
            total = Double.parseDouble(totalText);
        } catch (NumberFormatException e) {
            // El assertThat reportará el valor incorrecto con contexto claro
        }
        assertThat(total)
                .as("El total del carrito debería ser mayor a cero, pero se obtuvo: '%s'", totalText)
                .isGreaterThan(0);
    }

    /**
     * Verifica que los detalles del diálogo de confirmación contienen
     * el nombre del comprador tal como fue ingresado en el formulario.
     *
     * @param expectedName nombre esperado del comprador (ingresado en el formulario)
     */
    @Entonces("la confirmación debería contener el nombre del comprador {string}")
    public void laConfirmacionDeberiaContenerNombreComprador(String expectedName) {
        String details = theActorInTheSpotlight().asksFor(TheOrderConfirmation.details());
        assertThat(details)
                .as("Los detalles de confirmación deberían contener el nombre '%s'", expectedName)
                .contains(expectedName);
    }

    /**
     * Verifica que la confirmación incluye un identificador único de orden
     * (campo "Id:" del diálogo SweetAlert de DemoBlaze).
     */
    @Entonces("la confirmación debería incluir un identificador de orden")
    public void laConfirmacionDeberiaIncluirIdOrden() {
        String details = theActorInTheSpotlight().asksFor(TheOrderConfirmation.details());
        assertThat(details)
                .as("Los detalles de confirmación deberían incluir un identificador de orden (Id:)")
                .contains("Id:");
    }

    /**
     * Verifica que la confirmación muestra el monto total cobrado
     * (campo "Amount:" del diálogo SweetAlert de DemoBlaze).
     */
    @Entonces("la confirmación debería mostrar el monto total de la compra")
    public void laConfirmacionDeberiaMostrarMonto() {
        String details = theActorInTheSpotlight().asksFor(TheOrderConfirmation.details());
        assertThat(details)
                .as("Los detalles de confirmación deberían mostrar el monto total (Amount:)")
                .contains("Amount:");
    }
}

