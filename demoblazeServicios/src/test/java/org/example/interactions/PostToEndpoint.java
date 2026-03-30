package org.example.interactions;

import io.restassured.http.ContentType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Post;

/**
 * Interacción de bajo nivel que encapsula el envío de una petición POST
 * con cuerpo JSON a un endpoint específico de la API de DemoBlaze.
 */
public class PostToEndpoint implements Task {

    private final String endpoint;
    private final Object requestBody;

    public PostToEndpoint(String endpoint, Object requestBody) {
        this.endpoint = endpoint;
        this.requestBody = requestBody;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to(endpoint)
                        .with(request -> request
                                .contentType(ContentType.JSON)
                                .body(requestBody))
        );
    }

    /**
     * Crea una instancia instrumentada de la interacción para que Serenity
     * genere el reporte del paso correctamente.
     *
     * @param endpoint    Ruta relativa del endpoint (ej: "/signup")
     * @param requestBody Objeto a serializar como JSON en el cuerpo de la petición
     * @return instancia instrumentada de PostToEndpoint
     */
    public static PostToEndpoint with(String endpoint, Object requestBody) {
        return Tasks.instrumented(PostToEndpoint.class, endpoint, requestBody);
    }
}




