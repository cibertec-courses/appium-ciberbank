package edu.pe.cibertec.ciberbank.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/**
 * Runner para ejecutar el feature de servicios.
 * Genera reporte HTML en target/cucumber/servicios-report.html
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/servicios.feature")
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "edu.pe.cibertec.ciberbank.stepdefinitions" // 🔹 Ajustado: tu paquete real de StepDefinitions
)
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber/servicios-report.html"
)
public class ServiciosRunner {
}
