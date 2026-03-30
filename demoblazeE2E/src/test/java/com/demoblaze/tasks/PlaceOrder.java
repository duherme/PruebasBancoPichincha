package com.demoblaze.tasks;

import com.demoblaze.model.OrderData;
import com.demoblaze.ui.CartUI;
import com.demoblaze.ui.ConfirmationUI;
import com.demoblaze.ui.OrderModalUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Task: Completar el formulario de pedido y confirmar la compra.
 * <p>
 * Flujo:
 * 1. Hace clic en "Place Order".
 * 2. Rellena el formulario con los datos del pedido.
 * 3. Hace clic en "Purchase".
 * 4. Espera el diálogo de confirmación (SweetAlert).
 * <p>
 * Uso:
 * <pre>
 *   OrderData order = new OrderData.Builder()
 *       .name("Juan Test").country("Colombia").city("Bogotá")
 *       .creditCard("4111111111111111").month("12").year("2025")
 *       .build();
 *   actor.attemptsTo(PlaceOrder.withData(order));
 * </pre>
 */
public class PlaceOrder implements Task {

    private final OrderData orderData;

    public PlaceOrder(OrderData orderData) {
        this.orderData = orderData;
    }

    @Step("{0} completa el formulario de pedido y confirma la compra")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartUI.PLACE_ORDER_BUTTON),
                WaitUntil.the(OrderModalUI.NAME_FIELD, isVisible())
                         .forNoMoreThan(10).seconds(),
                Enter.theValue(orderData.getName()).into(OrderModalUI.NAME_FIELD),
                Enter.theValue(orderData.getCountry()).into(OrderModalUI.COUNTRY_FIELD),
                Enter.theValue(orderData.getCity()).into(OrderModalUI.CITY_FIELD),
                Enter.theValue(orderData.getCreditCard()).into(OrderModalUI.CREDIT_CARD_FIELD),
                Enter.theValue(orderData.getMonth()).into(OrderModalUI.MONTH_FIELD),
                Enter.theValue(orderData.getYear()).into(OrderModalUI.YEAR_FIELD),
                Click.on(OrderModalUI.PURCHASE_BUTTON),
                WaitUntil.the(ConfirmationUI.CONFIRMATION_TITLE, isVisible())
                         .forNoMoreThan(15).seconds()
        );
    }

    /** Método de fábrica expresivo. */
    public static PlaceOrder withData(OrderData orderData) {
        return Tasks.instrumented(PlaceOrder.class, orderData);
    }
}

