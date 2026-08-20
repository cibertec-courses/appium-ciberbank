package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    public IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IniciarSesion con(String usuario, String clave) {
        return new IniciarSesion(usuario, clave);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // 🔹 Se cambió CAMPO_USUARIO → INP_USUARIO
                Enter.theValue(usuario).into(LoginScreen.INP_USUARIO),
                // 🔹 Se cambió CAMPO_CLAVE → INP_CLAVE
                Enter.theValue(clave).into(LoginScreen.INP_CLAVE),
                OcultarTeclado.siEstaAbierto(),
                Click.on(LoginScreen.BOTON_INGRESAR)
        );
    }
}
