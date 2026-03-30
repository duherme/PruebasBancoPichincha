package com.demoblaze.tasks;

import com.demoblaze.ui.HomePageUI;
import com.demoblaze.ui.LoginModalUI;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Task: Iniciar sesión en DemoBlaze.
 * <p>
 * Uso:
 * <pre>
 *   actor.attemptsTo(Login.withCredentials("usuario", "contraseña"));
 * </pre>
 */
public class Login implements Task {

    private final String username;
    private final String password;

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Step("{0} inicia sesión con el usuario '#username'")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePageUI.LOGIN_BUTTON),
                WaitUntil.the(LoginModalUI.USERNAME_FIELD, isVisible())
                         .forNoMoreThan(10).seconds(),
                Enter.theValue(username).into(LoginModalUI.USERNAME_FIELD),
                Enter.theValue(password).into(LoginModalUI.PASSWORD_FIELD),
                Click.on(LoginModalUI.LOGIN_SUBMIT_BUTTON)
        );
    }

    /** Método de fábrica expresivo. */
    public static Login withCredentials(String username, String password) {
        return Tasks.instrumented(Login.class, username, password);
    }
}

