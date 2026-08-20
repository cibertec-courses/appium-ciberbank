# language: es
@perfil
Característica: Gestión de perfil y cierre de sesión

  Escenario: Cerrar sesión desde el perfil
    Dado que Jaime inició sesión con el usuario "jaime"
    Cuando pulsa el botón cerrar sesión
    Entonces se regresa a la pantalla de login

  Escenario: Botón atrás no reingresa al dashboard
    Dado que Jaime inició sesión con el usuario "jaime"
    Cuando pulsa el botón cerrar sesión
    Y presiona el botón atrás del sistema
    Entonces el botón atrás del sistema no reingresa al dashboard
