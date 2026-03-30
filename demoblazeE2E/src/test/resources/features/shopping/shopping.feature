# language: es
Característica: Compras en DemoBlaze
  Como cliente de DemoBlaze
  Quiero agregar productos al carrito y realizar una compra
  Para completar una transacción de compra exitosamente

  Antecedentes:
    Dado que el cliente está en la página principal de DemoBlaze

  @carrito @agregar
  Escenario: Agregar un producto al carrito exitosamente
    Cuando el cliente agrega el producto "Samsung galaxy s6" al carrito
    Entonces el producto "Samsung galaxy s6" debería estar en el carrito

  @compra @completa
  Escenario: Realizar una compra completa con datos válidos
    Dado que el cliente ha agregado el producto "Samsung galaxy s6" al carrito
    Cuando el cliente realiza el pedido con los siguientes datos:
      | nombre    | pais     | ciudad | tarjeta          | mes | año  |
      | Juan Test | Colombia | Bogotá | 4111111111111111 | 12  | 2025 |
    Entonces el cliente debería ver la confirmación del pedido

  @categorias
  Esquema del escenario: Navegar por las categorías de productos
    Cuando el cliente selecciona la categoría "<categoria>"
    Entonces debería ver la lista de productos de "<categoria>"

    Ejemplos:
      | categoria |
      | Phones    |
      | Laptops   |
      | Monitors  |

