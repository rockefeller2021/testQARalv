@navegacion
Feature: Navegacion pagina
  demo qa




  @usuarioStandar
  Scenario Outline: Yo navego a la pagina de demo qa.
    Given I navigate to www.saucedemo.com
    When Me logeo con <user>
    And ingreso <password>
    Then doy click en el boton e ingreso
    Examples:
    |user         |password    |
    |standard_user|secret_sauce|


  Scenario Outline: Despues del logeo realizo filtro de todos los producrtos
    When doy click en el icono de filtro
    And realizo filtro tomado cada elemento de la <seccion>
    Examples:
    |seccion|
    |Name (A to Z)|
    |Name (Z to A)|
    |Price (low to high)|
    |Price (high to low)|

  Scenario: De la pagina de producto selecciono uno y lo envio al carrito de compra
    When yo doy click en producto
    And lo envio al carrito de compra
    Then selecciono boton regresar a compra
    And selecciono otro producto
    And reviso carrito

  Scenario: Selecciono boton remover y quito una de las dos selecciones
    When en el carrito de compra selecciono boton remove
    And regreso al carrito
    Then selecciono un nuevo producto
    And reviso nuevamente carrito

  Scenario Outline: Me registro en la pagina
    When en el carrito selecciono boton resgiter
    And ingres mi <nombre> mi <apellido> y mi <codigo>
    Then selecciono botoncontinuar
    And finalizo la compra
    Examples:
    |nombre|apellido|codigo|
    |Roque |Diaz    |AAA-AA |












