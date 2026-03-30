package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import org.example.interactions.PostToEndpoint;
import org.example.model.UserCredentials;

/**
 * Tarea de alto nivel que representa el proceso de inicio de sesión (login)
 * de un usuario en la API de DemoBlaze.
 */
public class Login implements Task {

    private final UserCredentials credentials;

    public Login(UserCredentials credentials) {
        this.credentials = credentials;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                PostToEndpoint.with("/login", credentials)
        );
    }

    /**
     * Método de fábrica que crea una instancia instrumentada de la tarea Login.
     *
     * @param credentials Credenciales del usuario con las que se intenta iniciar sesión
     * @return instancia instrumentada de Login
     */
    public static Login withCredentials(UserCredentials credentials) {
        return Tasks.instrumented(Login.class, credentials);
    }
}




