package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ServiciosScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ServiciosScreen() {
    }

    // 🔹 Desplegable de empresa
    public static final Target SPINNER_EMPRESA =
            Target.the("desplegable de empresa").located(By.id(PAQUETE + "spn_empresa"));

    // 🔹 Campo suministro
    public static final Target CAMPO_SUMINISTRO =
            Target.the("campo suministro").located(By.id(PAQUETE + "inp_suministro"));

    // 🔹 Botón consultar
    public static final Target BOTON_CONSULTAR =
            Target.the("botón consultar").located(By.id(PAQUETE + "btn_consultar"));

    // 🔹 Mensaje de error servicio
    public static final Target ERROR_SERVICIO =
            Target.the("mensaje de error del servicio").located(By.id(PAQUETE + "error_servicio"));

    // 🔹 Titular del suministro
    public static final Target TITULAR =
            Target.the("titular del suministro").located(By.id(PAQUETE + "lbl_titular"));

    // 🔹 Monto deuda
    public static final Target DEUDA =
            Target.the("monto deuda").located(By.id(PAQUETE + "lbl_deuda"));

    // 🔹 Botón pagar
    public static final Target BOTON_PAGAR =
            Target.the("botón pagar").located(By.id(PAQUETE + "btn_pagar"));

    // 🔹 Botón aceptar del diálogo
    public static final Target BOTON_ACPETAR_DIALOGO =
            Target.the("botón aceptar del diálogo").located(By.id("android:id/button1"));

    // 🔹 Mensaje pago exitoso (usado en QuestionsStepDefinitions)
    public static final Target MENSAJE_PAGO_EXITOSO =
            Target.the("mensaje pago exitoso").located(By.id(PAQUETE + "lbl_pago_exitoso"));

    // 🔹 Mensaje de pago fallido (extra para validaciones negativas)
    public static final Target MENSAJE_PAGO_FALLIDO =
            Target.the("mensaje pago fallido").located(By.id(PAQUETE + "lbl_pago_fallido"));

    // 🔹 Opción dinámica del desplegable
    public static Target opcionDelDesplegable(String opcion) {
        return Target.the("opción: " + opcion)
                .located(By.xpath("//android.widget.TextView[@resource-id='"
                        + PAQUETE + "lbl_spinner_opcion' and @text='" + opcion + "']"));
    }
}
