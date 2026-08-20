package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;


import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Task para esperar que la pantalla de transferencia se muestre. */
public class EsperarLaPantallaDeTransferencia implements Task {

    public static EsperarLaPantallaDeTransferencia queSeMuestre() {
        return instrumented(EsperarLaPantallaDeTransferencia.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Ensure.that(TransferenciaScreen.INP_MONTO).isDisplayed()
        );
    }
}
