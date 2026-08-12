package com.nttdata.hooks;

import com.nttdata.screens.AppConfigScreen;
import com.nttdata.steps.AppConfigSteps;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private final AppConfigSteps appConfigSteps = new AppConfigSteps();

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("========================================");
        System.out.println("[Hooks] Iniciando escenario: " + scenario.getName());
        System.out.println("========================================");
    }

    @AfterStep
    public void tomarCapturaPorPaso(Scenario scenario) {
        // Guarda la captura al terminar cada paso para el reporte
        adjuntarCaptura(scenario, "Paso: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        String estado = scenario.isFailed() ? "FALLIDO" : "EXITOSO";
        System.out.println("[Hooks] Escenario finalizado: " + scenario.getName() + " | Estado: " + estado);

        // Captura final del estado del escenario
        adjuntarCaptura(scenario, scenario.getName() + " - Estado: " + estado);

        // Cierra la app al terminar para no dejar abierta la sesion
        appConfigSteps.cerrarAplicacion("com.saucelabs.mydemoapp.android");
    }

    private void adjuntarCaptura(Scenario scenario, String nombreEvidencia) {
        try {
            if (AppConfigScreen.getDriver() != null) {
                byte[] screenshot = ((TakesScreenshot) AppConfigScreen.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", nombreEvidencia);
            }
        } catch (Exception e) {
            System.err.println("[Hooks] Error al tomar captura: " + e.getMessage());
        }
    }
}