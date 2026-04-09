@HU-13 @audit
Feature: Panel de auditoría del Super Admin (HU-13)

  Como Super Admin
  Quiero consultar el historial de auditoría de cambios en las reglas de un ecommerce
  Para rastrear quién modificó qué y cuándo

  @TC-018 @critico
  Scenario: Super Admin consulta el historial de auditoría filtrando por tipo de regla
    Given el Super Admin accede al panel de auditoría de un ecommerce con cambios registrados
    When consulta el historial filtrando por tipo de regla Temporada
    Then el sistema muestra una tabla cronológica con el usuario, la fecha, la regla afectada y los valores anterior y nuevo

  @TC-019 @critico
  Scenario Outline: Distintos actores acceden al panel de auditoría
    Given un "<actor>" accede al panel de auditoría "<contexto>"
    When intenta visualizar el historial de auditoría
    Then <resultado_esperado>

    Examples:
      | actor            | contexto         | resultado_esperado                          |
      | Super Admin      | con registros    | el historial de auditoría es visible        |
      | Super Admin      | sin registros    | se muestra una lista vacía de auditoría     |
      | STORE_ADMIN      | con registros    | el acceso al panel de auditoría es denegado |
      | usuario sin sesión| con registros   | el acceso al panel de auditoría es denegado |
