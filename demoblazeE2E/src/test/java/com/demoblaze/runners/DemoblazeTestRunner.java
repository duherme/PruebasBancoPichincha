package com.demoblaze.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner principal de pruebas E2E para DemoBlaze.
 * <p>
 * Usa {@link CucumberWithSerenity} como runner, lo que integra automáticamente
 * Cucumber con el motor de reportes de SerenityBDD.
 * <p>
 * Para ejecutar:
 * <pre>
 *   ./gradlew test            → ejecuta todos los escenarios
 *   ./gradlew test -Dtags="@login"   → ejecuta solo los escenarios con @login
 *   ./gradlew aggregate       → genera el reporte HTML de Serenity
 * </pre>
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "classpath:features",
        glue     = {"com.demoblaze.stepdefinitions"},
        plugin   = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json"
        },
        tags     = "not @ignore"
)
public class DemoblazeTestRunner {
    // Clase vacía – la configuración está en las anotaciones
}

