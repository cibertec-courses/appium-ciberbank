package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators de la pantalla de login. Todos por resource-id. */
public class LoginScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private LoginScreen() {
    }

    // 🔹 Campo usuario (usado en PerfilStepDefinitions y Tasks)
    public static final Target INP_USUARIO =
            Target.the("campo Usuario").located(By.id(PAQUETE + "inp_usuario"));

    // 🔹 Campo contraseña
    public static final Target INP_CLAVE =
            Target.the("campo Contraseña").located(By.id(PAQUETE + "inp_clave"));

    // 🔹 Botón ingresar
    public static final Target BOTON_INGRESAR =
            Target.the("botón Ingresar").located(By.id(PAQUETE + "btn_ingresar"));

    // 🔹 Mensajes de error
    public static final Target ERROR_USUARIO =
            Target.the("error del campo Usuario").located(By.id(PAQUETE + "err_usuario"));

    public static final Target ERROR_CLAVE =
            Target.the("error del campo Contraseña").located(By.id(PAQUETE + "err_clave"));

    public static final Target ERROR_LOGIN =
            Target.the("mensaje de error del login").located(By.id(PAQUETE + "err_login"));

    // 🔹 Botón reiniciar datos
    public static final Target BOTON_REINICIAR_DATOS =
            Target.the("enlace Reiniciar datos de prueba").located(By.id(PAQUETE + "btn_reiniciar_datos"));

    // 🔹 Compatibilidad con validación de campos vacíos
    public static final Target ERR_USUARIO =
            Target.the("mensaje obligatorio del usuario").located(By.id(PAQUETE + "err_usuario"));

    // 🔹 Botón cerrar sesión (usado en PerfilStepDefinitions)
    public static final Target BTN_CERRAR_SESION =
            Target.the("botón Cerrar sesión").located(By.id(PAQUETE + "btn_cerrar_sesion"));

    // 🔹 Mensaje de login exitoso (útil para Questions)
    public static final Target MSG_LOGIN_EXITOSO =
            Target.the("mensaje de login exitoso").located(By.id(PAQUETE + "msg_login_exitoso"));
}
