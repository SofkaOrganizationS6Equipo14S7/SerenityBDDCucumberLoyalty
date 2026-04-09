@HU-12 @discount-history
Feature: Historial de descuentos aplicados (HU-12)

  Como usuario de lealtad
  Quiero consultar el historial de descuentos aplicados en las transacciones
  Para auditar el impacto de las reglas de descuento en las ventas

  @TC-013 @critico
  Scenario: Usuario LOYALTY consulta el historial de descuentos de la última semana
    Given un usuario LOYALTY autenticado con transacciones registradas en los últimos siete días
    When consulta el historial de descuentos aplicados filtrando por esa semana
    Then el sistema muestra el listado de transacciones con su identificador, fecha, reglas aplicadas, descuento calculado y descuento final

  @TC-014 @critico
  Scenario: Las transacciones con descuento recortado son resaltadas sin datos personales
    Given existen transacciones en las que el descuento fue reducido por el tope máximo configurado
    When el usuario LOYALTY visualiza esas transacciones en el historial
    Then el sistema las resalta claramente y no expone ningún dato personal del comprador

  @TC-015 @medio
  Scenario: El séptimo día de retención es incluido en el historial
    Given el usuario LOYALTY aplica un filtro de historial que incluye exactamente el séptimo día de retención
    When el sistema procesa la consulta
    Then los registros del séptimo día son incluidos en el resultado

  @TC-016 @medio
  Scenario: Registros fuera del período de retención son excluidos
    Given el usuario LOYALTY aplica un filtro que solicita datos más allá del período de retención de siete días
    When el sistema procesa la consulta
    Then los registros anteriores al límite de retención no aparecen en el resultado

  @TC-017 @alto
  Scenario Outline: Distintos actores consultan el historial de descuentos
    Given un "<actor>" consulta el historial de descuentos
    When se procesa la consulta de historial
    Then <resultado_esperado>

    Examples:
      | actor                              | resultado_esperado                                      |
      | usuario LOYALTY con transacciones  | el listado de transacciones es visible                  |
      | usuario LOYALTY sin transacciones  | se muestra una lista vacía                              |
      | usuario sin sesión activa          | el acceso es denegado                                   |
