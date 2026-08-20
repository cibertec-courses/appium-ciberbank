package edu.pe.cibertec.ciberbank.stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;

import static edu.pe.cibertec.ciberbank.userinterface.LoginScreen.*;
import static edu.pe.cibertec.ciberbank.userinterface.ServiciosScreen.*;

public class QuestionsStepDefinitions {

    private Actor jaime = Actor.named("Jaime");

    @Entonces("debería ver el mensaje {string}")
    public void validarMensaje(String mensaje) {
        Ensure.that(ERROR_LOGIN.resolveFor(jaime).getText()).isEqualTo(mensaje);
    }

    @Entonces("el botón ingresar debería estar deshabilitado")
    public void validarBotonIngresarDeshabilitado() {
        Ensure.that(BOTON_INGRESAR.resolveFor(jaime).isEnabled()).isFalse();
    }

    @Entonces("debería ver el mensaje de pago exitoso")
    public void validarPagoExitoso() {
        Ensure.that(MENSAJE_PAGO_EXITOSO.resolveFor(jaime).isVisible()).isTrue();
    }
}
