package org.example.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

/**
 * Preguntas sobre la última respuesta HTTP recibida por el actor.
 *
 * NOTA: Este paquete es una excepción deliberada a la convención de
 * nomenclatura de Java para clases (PascalCase). El nombre en minúsculas
 * permite una lectura fluida en las aserciones del estilo ScreenPlay:
 *   actor.should(seeThat(the_response.statusCode(), is(200)));
 */
public class the_response {

    /**
     * Pregunta que obtiene el código de estado HTTP de la última respuesta.
     *
     * @return Question<Integer> con el código de estado HTTP
     */
    public static Question<Integer> statusCode() {
        return actor -> SerenityRest.lastResponse().statusCode();
    }

    /**
     * Pregunta que obtiene el cuerpo completo de la última respuesta como String.
     *
     * @return Question<String> con el cuerpo de la respuesta en texto plano
     */
    public static Question<String> body() {
        return actor -> SerenityRest.lastResponse().body().asString();
    }
}

