package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import org.example.interactions.PostToEndpoint;
import org.example.model.UserCredentials;

/**
 * Tarea de alto nivel que representa el proceso de registro (signup)
 * de un usuario en la API de DemoBlaze.
 */
public class Signup implements Task {

    private final UserCredentials credentials;

    public Signup(UserCredentials credentials) {
        this.credentials = credentials;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                PostToEndpoint.with("/signup", credentials)
        );
    }

    /**
     * Método de fábrica que crea una instancia instrumentada de la tarea Signup.
     *
     * @param credentials Credenciales del usuario a registrar
     * @return instancia instrumentada de Signup
     */
    public static Signup withCredentials(UserCredentials credentials) {
        return Tasks.instrumented(Signup.class, credentials);
    }
}




