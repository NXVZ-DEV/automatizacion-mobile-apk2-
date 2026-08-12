# language: es
# encoding: utf-8
@CarritoSauceLabs @Regresion
Característica: Validar la funcionalidad del carrito de compras en SauceLabs Mobile

  Esquema del escenario: <ESCENARIO>: Validar la funcionalidad del carrito de compras para <PRODUCTO>
    Dado estoy en la aplicación de SauceLabs
    Y valido que carguen correctamente los productos en la galeria
    Cuando agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Entonces valido el carrito de compra actualice correctamente

    Ejemplos:
      | ESCENARIO   | PRODUCTO                 | UNIDADES |
      | Escenario 1 | Sauce Labs Backpack      | 1        |
      | Escenario 2 | Sauce Labs Bolt T-Shirt  | 1        |
      | Escenario 3 | Sauce Labs Bike Light    | 2        |