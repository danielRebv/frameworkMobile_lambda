Feature: login app

  @Regresion @Login @TestTag
  Scenario Outline: login exitoso
    Given el usuario abre la app
    When se dirige al login
    Then realiza el login con "<usuario>" y "<contrasena>"
    Examples:
      | usuario | contrasena|
      |bod@example.com|10203040   |
     #||10203040   |