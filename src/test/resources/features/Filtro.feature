Feature: Validar el funcionamiento de los filtros

  @Filtrado-Productos
  Scenario: Filtrar los productos
    Given El usuario se encuentra en la pagina principal
    When Selecciona el filtrado de menor a mayor por precio
    Then El sistema organiza los productos de menor a mayor por el precio
    When Selecciona filtrado por una categoria
    Then El sistema muestra los productos que pertenecen a la categoria "Hand Tools"

