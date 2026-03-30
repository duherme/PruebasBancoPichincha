package com.demoblaze.stepdefinitions;

import com.demoblaze.model.OrderData;
import com.demoblaze.questions.ProductInCart;
import com.demoblaze.questions.TheOrderConfirmation;
import com.demoblaze.questions.TheProductList;
import com.demoblaze.tasks.AddProductToCart;
import com.demoblaze.tasks.NavigateToCart;
import com.demoblaze.tasks.PlaceOrder;
import com.demoblaze.tasks.SelectCategory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Definición de pasos en español para las funcionalidades de compra.
 * Implementa el patrón ScreenPlay usando Actors, Tasks y Questions.
 */
public class ShoppingStepDefinitions {

    // ── Given / Dado ──────────────────────────────────────────────────────────

    @Dado("que el cliente ha agregado el producto {string} al carrito")
    public void elClienteHaAgregadoElProductoAlCarrito(String productName) {
        theActorInTheSpotlight().attemptsTo(
                AddProductToCart.called(productName),
                NavigateToCart.page()
        );
    }

    // ── When / Cuando ─────────────────────────────────────────────────────────

    @Cuando("el cliente agrega el producto {string} al carrito")
    public void elClienteAgregaElProductoAlCarrito(String productName) {
        theActorInTheSpotlight().attemptsTo(
                AddProductToCart.called(productName)
        );
    }

    @Cuando("el cliente realiza el pedido con los siguientes datos:")
    public void elClienteRealizaElPedido(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        Map<String, String> data = rows.get(0);

        OrderData orderData = new OrderData.Builder()
                .name(data.get("nombre"))
                .country(data.get("pais"))
                .city(data.get("ciudad"))
                .creditCard(data.get("tarjeta"))
                .month(data.get("mes"))
                .year(data.get("año"))
                .build();

        theActorInTheSpotlight().attemptsTo(
                PlaceOrder.withData(orderData)
        );
    }

    @Cuando("el cliente selecciona la categoría {string}")
    public void elClienteSeleccionaLaCategoria(String categoryName) {
        theActorInTheSpotlight().attemptsTo(
                SelectCategory.named(categoryName)
        );
    }

    // ── Then / Entonces ───────────────────────────────────────────────────────

    @Entonces("el producto {string} debería estar en el carrito")
    public void elProductoDeberiaEstarEnElCarrito(String productName) {
        theActorInTheSpotlight().attemptsTo(
                NavigateToCart.page()
        );
        Boolean inCart = theActorInTheSpotlight().asksFor(ProductInCart.named(productName));
        assertThat(inCart)
                .as("El producto '%s' debería encontrarse en el carrito", productName)
                .isTrue();
    }

    @Entonces("el cliente debería ver la confirmación del pedido")
    public void elClienteDeberiaVerLaConfirmacion() {
        String confirmationTitle = theActorInTheSpotlight()
                .asksFor(TheOrderConfirmation.title());
        assertThat(confirmationTitle)
                .as("Debería mostrarse el título de confirmación de compra")
                .containsIgnoringCase("Thank you for your purchase!");
    }

    @Entonces("debería ver la lista de productos de {string}")
    public void deberiaVerLaListaDeProductos(String categoryName) {
        Boolean hasProducts = theActorInTheSpotlight().asksFor(TheProductList.isNotEmpty());
        assertThat(hasProducts)
                .as("Debería haber productos en la categoría '%s'", categoryName)
                .isTrue();
    }
}
