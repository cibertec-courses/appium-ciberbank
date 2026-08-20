# language: es
@questions
Característica: Validaciones adicionales en la app

  Escenario: Validar mensaje de error en login
    Dado que Jaime intenta iniciar sesión con usuario vacío
    Entonces debería ver el mensaje "Usuario obligatorio"

  Escenario: Validar estado del botón ingresar
    Dado que Jaime no ha llenado los campos de login
    Entonces el botón ingresar debería estar deshabilitado

  Escenario: Validar mensaje de pago exitoso
    Dado que Jaime realiza un pago de servicio
    Entonces debería ver el mensaje "Pago realizado con éxito"
