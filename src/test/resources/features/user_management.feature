@HU-03 @user-management
Feature: Gestión de usuarios por STORE_ADMIN (HU-03)

  Como STORE_ADMIN autenticado
  Quiero registrar y consultar usuarios de mi tienda
  Para administrar el acceso a mi ecommerce

  @TC-003 @medio
  Scenario: STORE_ADMIN consulta el listado de usuarios de una tienda sin usuarios
    Given un STORE_ADMIN autenticado cuyo ecommerce no tiene usuarios registrados todavía
    When consulta el listado de usuarios
    Then el sistema muestra una lista vacía sin errores
