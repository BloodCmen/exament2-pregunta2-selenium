Feature: Inicio de sesión en AcmeBank

  Scenario: Login exitoso
    Given la página de login se encuentra abierta
    When se completa el formulario con el usuario "admin" y la contraseña "12345" y se presiona Login
    Then se verifica que aparece el mensaje "Bienvenido, admin"