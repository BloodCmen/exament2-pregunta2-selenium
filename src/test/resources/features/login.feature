Feature: Inicio de sesión en AcmeBank

  Scenario: Login exitoso
    Given la página de login se encuentra abierta
    When se completa el formulario con el usuario "admin" y la contraseña "12345" y se presiona Login
    Then se verifica que aparece el mensaje "Bienvenido, admin"


  Scenario: Credenciales inválidas
    Given la página de login se encuentra abierta
    When se completa el formulario con el usuario "incorrecto" y la contraseña "incorrecta" y se presiona Login
    Then se verifica que aparece el mensaje "Credenciales inválidas"

  Scenario: Campos vacíos
    Given la página de login se encuentra abierta
    When se completa el formulario con el usuario "" y la contraseña "" y se presiona Login
    Then se verifica que aparece el mensaje "Todos los campos son obligatorios"