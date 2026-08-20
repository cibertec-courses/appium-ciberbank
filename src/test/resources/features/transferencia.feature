# language: es

Característica: Transferencia en CiberBank
  Como cliente del banco
  Quiero transferir dinero a otra cuenta
  Para mover fondos de manera segura

  @transferencia
  Escenario: Transferencia exitosa
    Dado que Jaime está en la pantalla de transferencia
    Cuando ingresa el monto "500.00" y selecciona la cuenta destino "Cuenta Ahorros"
    Y confirma la transferencia
    Entonces debería ver el mensaje "Transferencia realizada con éxito"

  @transferencia
  Escenario: Transferencia con saldo insuficiente
    Dado que Jaime está en la pantalla de transferencia
    Cuando ingresa el monto "10000.00" y selecciona la cuenta destino "Cuenta Ahorros"
    Y confirma la transferencia
    Entonces debería ver el mensaje de error "Saldo insuficiente"

  @transferencia
  Esquema del escenario: Transferencias inválidas
    Dado que Jaime está en la pantalla de transferencia
    Cuando ingresa el monto "<monto>" y selecciona la cuenta destino "<cuenta>"
    Y confirma la transferencia
    Entonces debería ver el mensaje de error "<mensaje>"

    Ejemplos:
      | monto     | cuenta          | mensaje                        |
      | -50.00    | Cuenta Ahorros  | El monto debe ser positivo     |
      |           | Cuenta Ahorros  | El monto es obligatorio        |
      | 200.00    |                 | La cuenta destino es obligatoria |
