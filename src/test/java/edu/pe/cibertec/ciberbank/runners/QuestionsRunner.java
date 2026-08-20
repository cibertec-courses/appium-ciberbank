

package edu.pe.cibertec.ciberbank.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/questions.feature",
        glue = "edu.pe.cibertec.ciberbank.stepdefinitions",
        tags = "@questions"
)
public class QuestionsRunner {
}
