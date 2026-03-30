# language: es
Característica: Compra E2E completa en DemoBlaze - Pruebas Pichincha
  Como cliente autenticado de DemoBlaze
  Quiero agregar múltiples productos al carrito y completar una compra
  Para validar el flujo de compra de extremo a extremo (E2E)

  Antecedentes:
    Dado que el cliente está en la página principal de DemoBlaze

  @pichincha @e2e @compra-completa
  Escenario: Flujo E2E completo - autenticación, dos productos, carrito y compra confirmada

    # ── 1. Autenticación ─────────────────────────────────────────────────────
    Cuando el cliente inicia sesión con usuario "pruebaSofka" y contraseña "pruebaSofka123"
    Entonces el cliente debería ver su nombre de usuario en la barra de navegación

    # ── 2. Agregar dos productos al carrito ──────────────────────────────────
    Cuando el cliente agrega los siguientes productos al carrito:
      | Samsung galaxy s6 |
      | Nokia lumia 1520  |

    # ── 3. Visualizar el carrito y verificar ambos productos ─────────────────
    Cuando el cliente navega al carrito de compras
    Entonces el carrito debería mostrar el producto "Samsung galaxy s6"
    Y el carrito debería mostrar el producto "Nokia lumia 1520"
    Y el total del carrito debería ser mayor a cero

    # ── 4. Completar el formulario de compra ─────────────────────────────────
    Cuando el cliente realiza el pedido con los siguientes datos:
      | nombre        | pais    | ciudad | tarjeta          | mes | año  |
      | Ana Pichincha | Ecuador | Quito  | 4111111111111111 | 06  | 2026 |

    # ── 5. Verificaciones E2E de la confirmación de compra ───────────────────
    Entonces el cliente debería ver la confirmación del pedido
    Y la confirmación debería contener el nombre del comprador "Ana Pichincha"
    Y la confirmación debería incluir un identificador de orden
    Y la confirmación debería mostrar el monto total de la compra

