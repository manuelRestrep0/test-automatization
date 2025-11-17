Feature: Flujo completo de un usuario nuevo en Parabank

  Scenario: Registro, solicitud de loan, transferencia y verificacion de la transaccion
    Given que el usuario se registra en Parabank
    When solicita un loan exitosamente
    And transfiere la mitad del valor del loan a otra cuenta
    And ingresa a la seccion donde visualiza la informacion de sus cuentas
    And ingresa a la cuenta desde donde se hizo la transferencia
    Then debe visualizar la transaccion de salida por el valor transferido