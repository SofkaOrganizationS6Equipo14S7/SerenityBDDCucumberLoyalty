@HU-05 @api-keys
Feature: Gestión de claves de acceso por Super Admin (HU-05)

  Como Super Admin del sistema de lealtad
  Quiero generar y consultar claves de acceso para las tiendas
  Para habilitar la integración segura de cada ecommerce

  @TC-009 @critico
  Scenario Outline: Distintos actores intentan generar una clave de acceso
    Given un "<actor>" que intenta generar una clave para "<tienda>"
    When intenta la operación de generación de clave
    Then <resultado_esperado>

    Examples:
      | actor                         | tienda            | resultado_esperado                                          |
      | Super Admin                   | tienda inexistente| la operación es rechazada por tienda no encontrada          |
      | usuario sin sesión            | tienda válida     | la operación es rechazada por falta de autenticación        |
      | STORE_ADMIN                   | tienda válida     | la operación es rechazada por permisos insuficientes        |
