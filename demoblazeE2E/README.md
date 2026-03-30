# DemoBlaze E2E – Automatización con SerenityBDD + ScreenPlay

Proyecto de automatización de pruebas end-to-end para [DemoBlaze](https://www.demoblaze.com/) construido con **SerenityBDD**, el patrón **ScreenPlay**, **Cucumber** (Gherkin en español) y **Chrome WebDriver**.

---

## 🏗️ Arquitectura del proyecto

```
src/test/
├── java/com/demoblaze/
│   ├── interactions/          # Interacciones personalizadas de bajo nivel
│   │   └── AcceptAlert.java         → Acepta alertas JavaScript
│   ├── model/                 # Objetos de datos / DTOs
│   │   ├── UserData.java            → Credenciales de usuario
│   │   └── OrderData.java           → Datos del formulario de compra (Builder)
│   ├── questions/             # Questions: consultas sobre el estado de la UI
│   │   ├── TheWelcomeMessage.java   → Nombre de usuario en el navbar
│   │   ├── ProductInCart.java       → ¿El producto está en el carrito?
│   │   ├── TheOrderConfirmation.java→ Título del diálogo de confirmación
│   │   └── TheProductList.java      → ¿Hay productos en la lista?
│   ├── runners/               # Runners de JUnit/Cucumber
│   │   └── DemoblazeTestRunner.java
│   ├── stepdefinitions/       # Glue code: pasos de Cucumber en español
│   │   ├── Hooks.java               → Before/After (setup del Stage)
│   │   ├── LoginStepDefinitions.java
│   │   └── ShoppingStepDefinitions.java
│   ├── tasks/                 # Tasks: acciones de alto nivel del Actor
│   │   ├── NavigateToHome.java      → Abrir la página principal
│   │   ├── Login.java               → Iniciar sesión
│   │   ├── AddProductToCart.java    → Agregar producto al carrito
│   │   ├── NavigateToCart.java      → Ir al carrito
│   │   ├── PlaceOrder.java          → Completar formulario de compra
│   │   └── SelectCategory.java      → Filtrar por categoría
│   └── ui/                    # UI Maps: selectores de elementos de la página
│       ├── HomePageUI.java
│       ├── LoginModalUI.java
│       ├── SignUpModalUI.java
│       ├── ProductDetailUI.java
│       ├── CartUI.java
│       ├── OrderModalUI.java
│       └── ConfirmationUI.java
└── resources/
    ├── features/
    │   ├── login/
    │   │   └── login.feature        → Escenarios de inicio de sesión
    │   └── shopping/
    │       └── shopping.feature     → Escenarios de compra
    ├── serenity.conf                → Configuración tipada de Serenity
    └── cucumber.properties          → Configuración de Cucumber
```

---

## 🧩 Patrón ScreenPlay

```
┌─────────────────────────────────────────────────────────────┐
│                         ACTOR                               │
│   "el cliente" (instancia de OnlineCast con BrowseTheWeb)  │
└──────────────────────────┬──────────────────────────────────┘
                           │ attemptsTo()
           ┌───────────────┼───────────────┐
           ▼               ▼               ▼
        TASKS          INTERACTIONS    QUESTIONS
  (alto nivel)        (bajo nivel)   (estado UI)
  Login.java          AcceptAlert    TheWelcomeMessage
  AddProductToCart    Click          ProductInCart
  PlaceOrder          Enter          TheOrderConfirmation
                      Open
                       │
                       ▼
                    UI MAPS
               (Target selectors)
               HomePageUI
               LoginModalUI
               CartUI ...
```

---

## ⚙️ Configuración

### Prerrequisitos
| Herramienta | Versión mínima |
|-------------|----------------|
| Java JDK    | 11             |
| Chrome      | 114+           |
| Gradle      | Wrapper incluido (no requiere instalación) |

> **Nota:** SerenityBDD descarga automáticamente `chromedriver` gracias a `webdriver.autodownload=true`.

### Dependencias principales (`build.gradle`)
| Dependencia                                      | Versión |
|--------------------------------------------------|---------|
| `serenity-gradle-plugin` *(Gradle plugin)*       | 4.3.2   |
| `serenity-core`                                  | 4.1.4   |
| `serenity-cucumber`                              | 4.1.4   |
| `serenity-screenplay`                            | 4.1.4   |
| `serenity-screenplay-webdriver`                  | 4.1.4   |
| `cucumber-java`                                  | 7.15.0  |
| `junit`                                          | 4.13.2  |

---

## ▶️ Ejecución

```powershell
# Ejecutar TODOS los escenarios (el reporte se genera automáticamente al final)
.\gradlew clean test

# Filtrar por tag — usar -Ptags (compatible con PowerShell)
.\gradlew clean test -Ptags="@e2e"
.\gradlew clean test -Ptags="@login"
.\gradlew clean test -Ptags="@carrito"
.\gradlew clean test -Ptags="@login and @exitoso"
.\gradlew clean test -Ptags="not @ignore"

# Regenerar el reporte SIN volver a correr los tests
.\gradlew aggregate

# Alternativa con -D (requiere comillas alrededor del argumento completo)
.\gradlew clean test "-Dcucumber.filter.tags=@login"

# Modo headless (sin ventana del navegador)
.\gradlew clean test -Ptags="@login" -Penvironment=headless
```

> ⚠️ **Usar siempre `clean` antes de `test` en Windows**: el archivo binario
> de resultados de Gradle (`build/test-results/test/binary/output.bin`) puede
> quedar bloqueado entre ejecuciones. `clean` elimina ese directorio y garantiza
> una ejecución limpia.

> ⚠️ **PowerShell y el flag `-D`**: Usa siempre **`-Ptags`** en PowerShell.

> ℹ️ **Reporte en todos los casos**: `ignoreFailures = true` hace que la tarea
> `test` de Gradle siempre finalice como `SUCCESS`. El reporte se genera
> correctamente **independientemente de la combinación de resultados**.

El reporte HTML se genera en: `target/site/serenity/index.html`

---

## 📊 Generación del reporte

El flujo de generación ocurre en dos fases automáticas:

```
1. test (JVM hijo — proceso forked de Gradle)
   └─ CucumberWithSerenity ejecuta los escenarios
       ├─ Escribe JSON de resultados → target/site/serenity/*.json
       └─ Captura screenshots       → target/site/serenity/*.png

2. aggregate (plugin net.serenity-bdd.serenity-gradle-plugin 4.3.2)
   └─ Serenity Reports Generator oficial:
       ├─ index.html               → Reporte principal con resumen
       ├─ <hash>.html (×N)         → Página de detalle por escenario
       ├─ static/ (CSS, JS, fuentes)→ Assets correctamente copiados desde el JAR
       └─ capabilities.html        → Vista por funcionalidades
```

> **Nota técnica:** La tarea `aggregate` es provista por el plugin oficial
> `net.serenity-bdd.serenity-gradle-plugin` (v4.3.2), compatible con Gradle 8.x.
> El plugin copia correctamente todos los assets estáticos (CSS, JS, fuentes)
> y genera links internos con rutas relativas, lo que garantiza que el reporte
> se visualice correctamente al abrirlo desde el sistema de archivos o un servidor.
>
> Tareas adicionales del plugin:
> - `clearReports` → se ejecuta automáticamente con `clean` (limpia `target/site/serenity`)
> - `checkOutcomes` → se ejecuta con `check`, falla el build si hay tests fallidos
> - `reports` → genera reportes extendidos

---

## 🔐 Credenciales de prueba

> ⚠️ DemoBlaze requiere registro previo. Crea un usuario en https://www.demoblaze.com/ antes de ejecutar los escenarios de login.

Actualiza las credenciales en el feature file:

```gherkin
Cuando el cliente inicia sesión con usuario "TU_USUARIO" y contraseña "TU_PASSWORD"
```

---

## 📂 Reportes generados

| Reporte              | Ubicación                             |
|----------------------|---------------------------------------|
| Serenity HTML        | `target/site/serenity/index.html`     |
| Serenity screenshots | `target/site/serenity/*.png`          |
| Serenity JSON        | `target/site/serenity/*.json`         |

---

## 🏷️ Tags disponibles

| Tag           | Descripción                       |
|---------------|-----------------------------------|
| `@login`      | Todos los escenarios de login     |
| `@exitoso`    | Flujos de login exitoso           |
| `@fallido`    | Flujos de login fallido           |
| `@carrito`    | Escenarios de carrito             |
| `@compra`     | Escenarios de compra completa     |
| `@categorias` | Navegación por categorías         |
| `@ignore`     | Escenarios excluidos del runner   |

---

## 📸 Evidencias (capturas de pantalla)

Las capturas se configuran con `serenity.take.screenshots`:

| Valor           | Comportamiento                                    |
|-----------------|---------------------------------------------------|
| `FOR_EACH_ACTION` | Captura tras cada acción WebDriver *(activo)*   |
| `AFTER_EACH_STEP` | Captura al terminar cada paso Cucumber          |
| `FOR_FAILURES`    | Solo cuando el test falla                       |
| `DISABLED`        | Sin capturas                                    |

Las capturas se almacenan en `target/site/serenity/*.png` y se vinculan automáticamente a cada paso del escenario en el reporte HTML.
