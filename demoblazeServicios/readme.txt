===================================================
 PROYECTO: DemoBlaze API Test Automation
 Framework: SerenityBDD + Screenplay + RestAssured
===================================================

PRE-REQUISITOS
--------------
1. Java JDK 11 o superior instalado y configurado en el PATH.
   Verificar con: java -version

2. Conexion a Internet activa (las pruebas consumen la API remota de DemoBlaze).

3. No es necesario instalar Gradle manualmente; el proyecto incluye
   el Gradle Wrapper (gradlew).

INSTRUCCIONES DE EJECUCION
---------------------------

PASO 1 - Abrir una terminal (CMD o PowerShell) y navegar al directorio raiz del proyecto:

   cd "C:\ruta\al\proyecto\demoblazeServicios"

PASO 2 - (Opcional) Limpiar compilaciones anteriores:

   Windows:  ./gradlew clean
   Linux/Mac: ./gradlew clean

PASO 3 - Ejecutar todas las pruebas y generar el reporte de Serenity:

   Windows:  ./gradlew clean test
   Linux/Mac: ./gradlew clean test

   Serenity agrega automaticamente el reporte al finalizar los tests
   gracias a la tarea "aggregate" enlazada con "test.finalizedBy(aggregate)".

PASO 4 - Abrir el reporte HTML generado por Serenity BDD:

   Ruta del reporte: target/site/serenity/index.html

   En Windows puede abrirlo directamente con:
   start target\site\serenity\index.html

EJECUCION POR SUITE INDIVIDUAL
--------------------------------
Solo pruebas de Signup:
   ./gradlew test --tests "org.example.runners.SignupTest"

Solo pruebas de Login:
   ./gradlew test --tests "org.example.runners.LoginTest"

ESTRUCTURA DEL PROYECTO
------------------------
src/
  test/
    java/
      org/example/
        model/          -> UserCredentials.java
                           Clase POJO que representa las credenciales (username/password).

        interactions/   -> PostToEndpoint.java
                           Interaccion REST de bajo nivel reutilizable.
                           Encapsula el POST con Content-Type: application/json.

        tasks/          -> Signup.java
                           Tarea de alto nivel: registrar un usuario (POST /signup).
                        -> Login.java
                           Tarea de alto nivel: iniciar sesion (POST /login).

        questions/      -> the_response.java  [EXCEPCION de nomenclatura Java]
                           Preguntas sobre la ultima respuesta HTTP recibida.
                           Expone: statusCode() y body().

        runners/        -> SignupTest.java
                           Caso 1: Crear nuevo usuario.
                           Caso 2: Crear usuario ya existente.
                        -> LoginTest.java
                           Caso 3: Login con credenciales correctas.
                           Caso 4: Login con contrasena incorrecta.

    resources/
      serenity.conf     -> Configuracion minima de Serenity BDD.

CASOS DE PRUEBA
---------------
+----+--------------------------------------+---------------------+
| #  | Descripcion                          | Clase               |
+----+--------------------------------------+---------------------+
|  1 | Crear un nuevo usuario               | SignupTest           |
|  2 | Crear usuario ya existente           | SignupTest           |
|  3 | Login con credenciales correctas     | LoginTest           |
|  4 | Login con contrasena incorrecta      | LoginTest           |
+----+--------------------------------------+---------------------+

NOTAS
-----
- Los usernames en los tests se generan con timestamp para garantizar
  unicidad entre ejecuciones y evitar colisiones.

- En LoginTest, antes de los tests se crea automaticamente un usuario
  de prueba vía @BeforeAll usando RestAssured directo (sin reporte Serenity),
  ya que @BeforeAll requiere un metodo estatico.

- Si la version de Serenity indicada en build.gradle no esta disponible
  en Maven Central, actualizar el valor de 'serenityVersion' a la ultima
  version estable disponible en: https://mvnrepository.com/artifact/net.serenity-bdd

===================================================

