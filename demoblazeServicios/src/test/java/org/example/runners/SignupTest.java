package org.example.runners;

import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.example.model.UserCredentials;
import org.example.questions.the_response;
import org.example.tasks.Signup;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

/**
 * Pruebas del servicio REST de Signup de DemoBlaze.
 * Endpoint: POST https://api.demoblaze.com/signup
 *
 * Casos cubiertos:
 *  1. Crear un nuevo usuario exitosamente.
 *  2. Intentar crear un usuario ya existente.
 */
@ExtendWith(SerenityJUnit5Extension.class)
@DisplayName("Signup API - Registro de usuarios")
public class SignupTest {

    private static final String BASE_URL = "https://api.demoblaze.com";

    Actor actor = Actor.named("Tester de API")
            .whoCan(CallAnApi.at(BASE_URL));

    // -----------------------------------------------------------------------
    // Caso 1: Crear un nuevo usuario
    // -----------------------------------------------------------------------
    @Test
    @DisplayName("Crear un nuevo usuario exitosamente")
    void shouldCreateNewUser() {
        String uniqueUsername = "newUser_" + System.currentTimeMillis();
        UserCredentials credentials = new UserCredentials(uniqueUsername, "Test@123");

        actor.attemptsTo(
                Signup.withCredentials(credentials)
        );

        actor.should(
                seeThat("el código de estado HTTP es 200",
                        the_response.statusCode(), is(200)),
                seeThat("la respuesta no indica que el usuario ya existe",
                        the_response.body(), not(containsString("already exist")))
        );
    }

    // -----------------------------------------------------------------------
    // Caso 2: Intentar crear un usuario ya existente
    // -----------------------------------------------------------------------
    @Test
    @DisplayName("Intentar crear un usuario que ya existe")
    void shouldRejectDuplicateUser() {
        String uniqueUsername = "dupUser_" + System.currentTimeMillis();
        UserCredentials credentials = new UserCredentials(uniqueUsername, "Test@123");

        // Primer registro — debe ser exitoso
        actor.attemptsTo(
                Signup.withCredentials(credentials)
        );

        // Segundo registro con las mismas credenciales — debe rechazarse
        actor.attemptsTo(
                Signup.withCredentials(credentials)
        );

        actor.should(
                seeThat("el código de estado HTTP es 200",
                        the_response.statusCode(), is(200)),
                seeThat("el mensaje indica que el usuario ya existe",
                        the_response.body(), containsString("This user already exist."))
        );
    }
}

