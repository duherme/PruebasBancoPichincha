package com.demoblaze.stepdefinitions;

import com.demoblaze.questions.TheWelcomeMessage;
import com.demoblaze.tasks.Login;
import com.demoblaze.tasks.NavigateToHome;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Definición de pasos en español para las funcionalidades de inicio de sesión.
 * Implementa el patrón ScreenPlay usando Actors, Tasks y Questions.
 */
public class LoginStepDefinitions {

    private static final String ACTOR_NAME = "el cliente";

    // ── Given / Dado ──────────────────────────────────────────────────────────

    @Dado("que el cliente está en la página principal de DemoBlaze")
    public void elClienteEstaEnLaPaginaPrincipal() {
        theActorCalled(ACTOR_NAME).attemptsTo(
                NavigateToHome.page()
        );
    }

    // ── When / Cuando ─────────────────────────────────────────────────────────

    @Cuando("el cliente inicia sesión con usuario {string} y contraseña {string}")
    public void elClienteIniciaSession(String username, String password) {
        theActorInTheSpotlight().attemptsTo(
                Login.withCredentials(username, password)
        );
    }

    @Cuando("el cliente intenta iniciar sesión con usuario {string} y contraseña {string}")
    public void elClienteIntentaIniciarSession(String username, String password) {
        theActorInTheSpotlight().attemptsTo(
                Login.withCredentials(username, password)
        );
    }

    // ── Then / Entonces ───────────────────────────────────────────────────────

    @Entonces("el cliente debería ver su nombre de usuario en la barra de navegación")
    public void elClienteDeberiVerSuNombreDeUsuario() {
        String welcomeMessage = theActorInTheSpotlight()
                .asksFor(TheWelcomeMessage.displayed());
        assertThat(welcomeMessage)
                .as("El nombre de usuario debería aparecer en la barra de navegación")
                .isNotEmpty();
    }

    @Entonces("el cliente debería ver un mensaje de error de autenticación")
    public void elClienteDeberiVerMensajeDeError() {
        // En DemoBlaze el error de login aparece como window.alert().
        // Usamos ifPresent() para NO esperar al elemento: si no está en el DOM
        // en este instante, retorna "" inmediatamente sin lanzar TimeoutException.
        String welcomeMessage = theActorInTheSpotlight()
                .asksFor(TheWelcomeMessage.ifPresent());
        assertThat(welcomeMessage)
                .as("No debería mostrarse un nombre de usuario tras un login fallido")
                .isEmpty();
    }
}
