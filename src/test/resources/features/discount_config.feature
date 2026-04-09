@HU-09 @discount-config
Feature: Configuración de tope y prioridades de descuento (HU-09)

  Como administrador de lealtad
  Quiero configurar el tope máximo de descuento y asignar prioridades a los tipos de regla
  Para controlar el motor de descuentos cuando haya concurrencia entre reglas

  @TC-010 @critico
  Scenario: Administrador configura tope positivo y prioridades únicas
    Given el administrador configura un tope de descuento positivo y asigna prioridades únicas a cada tipo de regla
    When guarda la configuración
    Then la configuración queda activa y el motor la aplica para resolver concurrencia entre reglas

  @TC-011 @medio
  Scenario: Administrador configura el tope mínimo permitido
    Given el administrador configura un tope de descuento con el valor mínimo permitido
    When guarda la configuración con ese valor
    Then el sistema lo acepta y registra la configuración correctamente

  @TC-012 @critico
  Scenario Outline: Combinaciones válidas e inválidas de tope y prioridades
    Given el administrador prepara una configuración con tope "<tope>" y prioridades "<prioridades>"
    When intenta guardar la combinación
    Then <resultado_esperado>

    Examples:
      | tope     | prioridades  | resultado_esperado                                              |
      | válido   | únicas       | la configuración es aceptada y guardada                         |
      | cero     | únicas       | la configuración es rechazada por tope inválido                 |
      | válido   | duplicadas   | la configuración es rechazada por prioridades duplicadas        |
      | negativo | duplicadas   | la configuración es rechazada por tope y prioridades inválidos  |
