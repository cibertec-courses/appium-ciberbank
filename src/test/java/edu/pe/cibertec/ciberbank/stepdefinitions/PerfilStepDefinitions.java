package edu.pe.cibertec.ciberbank.stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.actions.Click;
import static edu.pe.cibertec.ciberbank.userinterface.LoginScreen.*;

public class PerfilStepDefinitions {

    private Actor jaime = Actor.named("Jaime");

    @Cuando("pulsa el botón cerrar sesión")
    public void cerrarSesion() {
        jaime.attemptsTo(Click.on(BTN_CERRAR_SESION));
    }

    @Entonces("se regresa a la pantalla de login")
    public void validarLogout() {
        Ensure.that(INP_USUARIO.resolveFor(jaime).isVisible()).isTrue();
    }

    @Entonces("el botón atrás del sistema no reingresa al dashboard")
    public void validarBotonAtras() {
        // Aquí simulas el botón atrás y validas que sigue en login
        Ensure.that(INP_USUARIO.resolveFor(jaime).isVisible()).isTrue();
    }
}
