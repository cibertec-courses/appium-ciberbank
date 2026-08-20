package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Task para realizar una transferencia. */
public class RealizarTransferencia implements Task {

    private final String monto;
    private final String cuentaDestino;
    private final boolean confirmar;

    public RealizarTransferencia(String monto, String cuentaDestino, boolean confirmar) {
        this.monto = monto;
        this.cuentaDestino = cuentaDestino;
        this.confirmar = confirmar;
    }

    public static RealizarTransferencia con(String monto, String cuentaDestino) {
        return instrumented(RealizarTransferencia.class, monto, cuentaDestino, false);
    }

    public static RealizarTransferencia confirmar() {
        return instrumented(RealizarTransferencia.class, "", "", true);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        if (!confirmar) {
            actor.attemptsTo(
                    Enter.theValue(monto).into(TransferenciaScreen.INP_MONTO),
                    SelectFromOptions.byVisibleText(cuentaDestino).from(TransferenciaScreen.SPN_CUENTA_DESTINO),
                    Click.on(TransferenciaScreen.BTN_TRANSFERIR)
            );
        } else {
            actor.attemptsTo(
                    Click.on(ConfirmacionScreen.BTN_ACEPTAR)
            );
        }
    }
}
