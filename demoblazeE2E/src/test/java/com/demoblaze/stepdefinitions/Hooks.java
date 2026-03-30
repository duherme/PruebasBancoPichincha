package com.demoblaze.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

/**
 * Hooks de Cucumber para configurar y limpiar el Stage de ScreenPlay
 * antes y después de cada escenario.
 */
public class Hooks {

    /**
     * Antes de cada escenario: inicializa el Stage con un OnlineCast,
     * lo que permite que los actores gestionen automáticamente el navegador.
     */
    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    /**
     * Después de cada escenario: cierra el Stage y libera los recursos
     * del navegador.
     */
    @After
    public void drawTheCurtain() {
        OnStage.drawTheCurtain();
    }
}

