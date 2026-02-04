# language: es

Característica: Registro de inversionista

  @EscenarioSinValor
  Escenario: Registrar inversionista con datos fijos
    Dado que un inversionista accede a la web
    Cuando el agrega Diego@Gmail.com,4654654654,Prueba1234@ de usuario
    Entonces el se registra correctamente