Feature: Flujo completo de compra en SauceDemo

  Scenario: Proceso completo de compra validando productos, precios y confirmacion
    Given que el usuario ingresa a la pagina de SauceDemo
    When inicia sesion correctamente

    And agrega dos productos al carrito
    Then el indicador del carrito debe mostrar "2"

    When abre el carrito
    Then los dos productos deben estar visibles

    And los precios del carrito deben coincidir con los del inventario

    When inicia el proceso de compra
    And completa el formulario de checkout

    Then debe mostrarse la pagina de resumen
    And el subtotal debe ser correcto
    And el total final debe incluir impuestos correctamente

    When finaliza la compra
    Then debe mostrarse el mensaje de confirmacion "Thank you for your order!"
