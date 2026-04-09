@HU-03 @HU-16 @user-update
Feature: Actualización de usuarios por actores autorizados (HU-03, HU-16)

  Como actor autorizado del sistema de lealtad
  Quiero actualizar los datos de un usuario dentro de mi ecommerce
  Para mantener la información del perfil al día sin perder la vinculación con la tienda

  @TC-004 @alto
  Scenario Outline: Un actor autorizado actualiza nombre y correo de un usuario
    Given un "<rol>" autenticado con un usuario "<usuario_objetivo>" en su ecommerce
    When actualiza el nombre a "<nuevo_nombre>" y el correo a "<nuevo_email>" de ese usuario
    Then el perfil refleja los nuevos datos y la vinculación con la tienda permanece intacta

    Examples:
      | rol         | usuario_objetivo | nuevo_nombre     | nuevo_email              |
      | STORE_ADMIN | usuario_estandar | Nuevo Nombre     | nuevo@tiendaX.com        |
      | SUPER_ADMIN | store_admin      | Admin Actualizado| admin.nuevo@tiendaX.com  |
