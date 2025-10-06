Feature: Acceso a la plataforma bancaria

  Scenario: Login exitoso con credenciales validas

    Given que el usuario esta en la pagina de login
    When escribe su nombre "admin" y clave "admin123"
    And presiona el boton entrar
    Then deberia ver el mensaje "Bienvenido, admin"