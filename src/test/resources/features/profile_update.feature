@HU-04 @profile
Feature: Actualización del perfil propio (HU-04)

  Como usuario autenticado
  Quiero actualizar mi perfil con un correo válido
  Para mantener mis datos de contacto actualizados

  @TC-005 @medio
  Scenario: Un usuario estándar actualiza su correo con un valor válido
    Given un usuario estándar autenticado con perfil existente
    When actualiza su correo a "a@b.c"
    Then el perfil refleja el nuevo correo y la vinculación con la tienda permanece

  @TC-005-B @medio
  Scenario: Un usuario estándar intenta actualizar su correo con un valor vacío
    Given un usuario estándar autenticado con perfil existente
    When actualiza su correo a ""
    Then el sistema informa que el correo es un dato requerido y no aplica los cambios
