package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators de la pantalla de transferencia. Todos por resource-id. */
public class TransferenciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    public static final Target INP_MONTO =
            Target.the("campo Monto").located(By.id(PAQUETE + "inp_monto"));

    public static final Target SPN_CUENTA_DESTINO =
            Target.the("spinner Cuenta destino").located(By.id(PAQUETE + "spn_cuenta_destino"));

    public static final Target BTN_TRANSFERIR =
            Target.the("botón Transferir").located(By.id(PAQUETE + "btn_transferir"));

    public static final Target ERR_MONTO =
            Target.the("error del campo Monto").located(By.id(PAQUETE + "err_monto"));

    public static final Target ERR_TRANSFERENCIA =
            Target.the("mensaje de error de transferencia").located(By.id(PAQUETE + "err_transferencia"));
}
