package com.demoblaze.tasks;

import com.demoblaze.ui.HomePageUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Task: Filtrar productos por categoría en la página principal.
 * <p>
 * Uso:
 * <pre>
 *   actor.attemptsTo(SelectCategory.named("Phones"));
 * </pre>
 */
public class SelectCategory implements Task {

    private final String categoryName;

    public SelectCategory(String categoryName) {
        this.categoryName = categoryName;
    }

    @Step("{0} selecciona la categoría '#categoryName'")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePageUI.categoryNamed(categoryName), isVisible())
                         .forNoMoreThan(10).seconds(),
                Click.on(HomePageUI.categoryNamed(categoryName)),
                WaitUntil.the(HomePageUI.PRODUCTS_LIST, isVisible())
                         .forNoMoreThan(10).seconds()
        );
    }

    /** Método de fábrica expresivo. */
    public static SelectCategory named(String categoryName) {
        return Tasks.instrumented(SelectCategory.class, categoryName);
    }
}

