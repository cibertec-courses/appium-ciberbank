package edu.pe.cibertec.ciberbank.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/**
 * Runner para ejecutar los escenarios del dashboard.
 * Genera reporte Serenity en paralelo.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/dashboard.feature") // 🔹 asegúrate de que el archivo exista en esta ruta exacta
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "edu.pe.cibertec.ciberbank.stepdefinitions" // 🔹 paquete real de tus StepDefinitions
)
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, io.cucumber.core.plugin.SerenityReporterParallel"
)
public class DashboardRunner {
}
