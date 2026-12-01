Feature: Cálculo del carrito de compras

  @carrito-calculo
  Scenario: Validar cálculo del total y actualización de cantidades en el carrito
    Given que el usuario se encuentra en la página principal de la tienda
    When agrega los siguientes productos al carrito:
      | producto                 | cantidad |
      | Combination Pliers       | 1        |
      | Pliers                   | 2        |
      | Bolt Cutters             | 3        |
    Then el total del carrito debería coincidir con el cálculo esperado
    When modifica la cantidad del producto "Combination Pliers" a 5 unidades en el carrito
    Then el total del carrito debería actualizarse y coincidir con el nuevo cálculo esperado