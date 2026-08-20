package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.drivers.DriverFactory;
import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeTransferencia;
import edu.pe.cibertec.ciberbank.tasks.RealizarTransferencia;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

class TransferenciaStepDefinitions {

    private AndroidDriver driver;

    @Before
    public void preparaEscenario() throws Exception {
        // Inicializa el driver de Appium
        driver = DriverFactory.getDriver();

        // Inicializa el escenario de actores de Serenity
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        // Cierra el driver de Appium
        DriverFactory.quitDriver();

        // Cierra el escenario de actores
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} está en la pantalla de transferencia")
    public void que_esta_en_la_pantalla_de_transferencia(String actor) {
        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeTransferencia.queSeMuestre()
        );
    }

    @Cuando("ingresa el monto {string} y selecciona la cuenta destino {string}")
    public void ingresa_el_monto_y_selecciona_la_cuenta_destino(String monto, String cuentaDestino) {
        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.con(monto, cuentaDestino)
        );
    }

    @Y("confirma la transferencia")
    public void confirma_la_transferencia() {
        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.confirmar()
        );
    }

    @Entonces("debería ver el mensaje {string}")
    public void deberia_ver_el_mensaje(String mensaje) {
        theActorInTheSpotlight().should(
                seeThat("el mensaje de confirmación", TextoDe.el(ConfirmacionScreen.MSG_CONFIRMACION), is(mensaje))
        );
    }

    @Entonces("debería ver el mensaje de error {string}")
    public void deberia_ver_el_mensaje_de_error(String mensaje) {
        theActorInTheSpotlight().should(
                seeThat("el mensaje de error de transferencia", TextoDe.el(TransferenciaScreen.ERR_TRANSFERENCIA), is(mensaje))
        );
    }
}
