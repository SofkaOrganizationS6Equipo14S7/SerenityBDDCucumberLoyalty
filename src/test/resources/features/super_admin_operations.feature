@HU-16 @super-admin
Feature: Operaciones globales del Super Admin (HU-16)

  Como Super Admin
  Quiero ejecutar operaciones de gestión de usuarios y ecommerces sin restricción de tienda
  Para administrar el sistema completo de lealtad de forma centralizada

  @TC-020 @medio
  Scenario: Super Admin consulta la lista global de ecommerces cuando no hay tiendas registradas
    Given el Super Admin consulta la lista global de ecommerces cuando no hay ninguna tienda registrada
    When consulta la lista global de ecommerces
    Then muestra una lista vacía de ecommerces sin errores

  @TC-021 @critico
  Scenario: Super Admin ejecuta operaciones CRUD sin restricción de ecommerce
    Given el Super Admin autenticado tiene ecommerces y usuarios existentes
    When ejecuta operaciones de crear STORE_ADMIN, listar ecommerces, eliminar STORE_ADMIN y reasignar usuario
    Then todas las operaciones son realizadas exitosamente sin restricción de ecommerce
