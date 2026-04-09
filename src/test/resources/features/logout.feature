@HU-01 @logout
Feature: Cierre de sesión del administrador (HU-01)

  Como administrador del sistema de lealtad
  Quiero cerrar mi sesión activa desde el Dashboard
  Para que nadie pueda reutilizar mi sesión

  @TC-001 @critico
  Scenario: Un administrador cierra su sesión y no puede acceder de nuevo con ella
    Given un administrador con sesión activa
    When cierra su sesión desde el Dashboard
    Then el sistema finaliza la sesión y cualquier intento de acceder nuevamente es rechazado
