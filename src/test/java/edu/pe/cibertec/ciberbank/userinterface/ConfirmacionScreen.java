package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators del diálogo de confirmación de transferencia. Todos por resource-id. */
public class ConfirmacionScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ConfirmacionScreen() {
    }

    public static final Target MSG_CONFIRMACION =
            Target.the("mensaje de confirmación").located(By.id(PAQUETE + "msg_confirmacion"));

    public static final Target BTN_ACEPTAR =
            Target.the("botón Aceptar").located(By.id(PAQUETE + "btn_aceptar"));

    public static final Target BTN_CANCELAR =
            Target.the("botón Cancelar").located(By.id(PAQUETE + "btn_cancelar"));
}
