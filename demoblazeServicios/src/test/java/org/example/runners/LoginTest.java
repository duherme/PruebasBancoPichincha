package org.example.runners;

import io.restassured.RestAssured;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.example.model.UserCredentials;
import org.example.questions.the_response;
import org.example.tasks.Login;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

/**
 * Pruebas del servicio REST de Login de DemoBlaze.
 * Endpoint: POST https://api.demoblaze.com/login
 *
 * Casos cubiertos:
 *  1. Login con usuario y contraseña correctos.
 *  2. Login con usuario y contraseña incorrectos.
 *
 * Precondición: En @BeforeAll se crea vía RestAssured (sin reporte Serenity)
 * el usuario de prueba que será utilizado en ambos casos de login.
 */
@ExtendWith(SerenityJUnit5Extension.class)
@DisplayName("Login API - Inicio de sesión")
public class LoginTest {

    private static final String BASE_URL = "https://api.demoblaze.com";

    // Credenciales del usuario de prueba — el timestamp garantiza unicidad por ejecución
    private static final String TEST_USERNAME = "loginTest_" + System.currentTimeMillis();
    private static final String TEST_PASSWORD = "Test@123";

    Actor actor = Actor.named("Tester de API")
            .whoCan(CallAnApi.at(BASE_URL));

    /**
     * Crea el usuario de prueba antes de que corran los tests de Login.
     * Se usa RestAssured directamente (sin instrumentación Serenity) porque
     * @BeforeAll requiere un método estático y la operación es solo de configuración.
     */
    @BeforeAll
    static void createTestUser() {
        RestAssured.given()
                .contentType("application/json")
                .body("{\"username\":\"" + TEST_USERNAME + "\",\"password\":\"" + TEST_PASSWORD + "\"}")
                .post(BASE_URL + "/signup");
    }

    // -----------------------------------------------------------------------
    // Caso 3: Login con usuario y contraseña correctos
    // -----------------------------------------------------------------------
    @Test
    @DisplayName("Login con usuario y contraseña correctos")
    void shouldLoginWithCorrectCredentials() {
        UserCredentials credentials = new UserCredentials(TEST_USERNAME, TEST_PASSWORD);

        actor.attemptsTo(
                Login.withCredentials(credentials)
        );

        actor.should(
                seeThat("el código de estado HTTP es 200",
                        the_response.statusCode(), is(200)),
                seeThat("la respuesta contiene el token de autenticación",
                        the_response.body(), containsString("Auth_token:"))
        );
    }

    // -----------------------------------------------------------------------
    // Caso 4: Login con contraseña incorrecta
    // -----------------------------------------------------------------------
    @Test
    @DisplayName("Login con contraseña incorrecta")
    void shouldRejectIncorrectPassword() {
        UserCredentials credentials = new UserCredentials(TEST_USERNAME, "wrongPassword");

        actor.attemptsTo(
                Login.withCredentials(credentials)
        );

        actor.should(
                seeThat("el código de estado HTTP es 200",
                        the_response.statusCode(), is(200)),
                seeThat("la respuesta indica contraseña incorrecta",
                        the_response.body(), containsString("Wrong password."))
        );
    }
}


