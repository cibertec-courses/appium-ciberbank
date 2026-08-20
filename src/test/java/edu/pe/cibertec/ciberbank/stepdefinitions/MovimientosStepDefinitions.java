package edu.pe.cibertec.ciberbank.stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import static edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen.*;
import edu.pe.cibertec.ciberbank.tasks.DesplazarLista;

public class MovimientosStepDefinitions {

    private Actor jaime = Actor.named("Jaime");

    @Cuando("abre la pantalla de movimientos")
    public void abrirMovimientos() {
        Ensure.that(LST_MOVIMIENTOS.resolveFor(jaime).isVisible()).isTrue();
    }

    @Entonces("debería ver el contador {string}")
    public void validarContador(String contador) {
        Ensure.that(TXT_CONTADOR.resolveFor(jaime).getText()).isEqualTo(contador);
    }

    @Cuando("desplaza la lista hasta el final")
    public void desplazarLista() {
        jaime.attemptsTo(DesplazarLista.hastaElFinal());
    }
}
