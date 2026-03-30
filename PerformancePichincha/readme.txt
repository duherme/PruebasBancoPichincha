================================================================================
  PRUEBA DE PERFORMANCE - SERVICIO DE LOGIN
  Proyecto: PerformancePichincha
  Fecha: Marzo 2026
================================================================================

TECNOLOGIAS REQUERIDAS
----------------------
  - Java JDK 11 o superior (recomendado Java 17 LTS)
    Descarga: https://adoptium.net/
  - Apache JMeter 5.6.3
    Descarga: https://archive.apache.org/dist/jmeter/binaries/apache-jmeter-5.6.3.zip
  - Sistema Operativo: Windows 10/11 (o Linux/macOS compatible)

ESTRUCTURA DEL PROYECTO
-----------------------
  PerformancePichincha/
  |-- LoginTest.jmx          Plan de prueba principal de JMeter
  |-- data/
  |   +-- users.csv          Archivo de datos con credenciales de usuarios
  |-- results/               Directorio de salida de resultados (generado al ejecutar)
  |-- readme.txt             Este archivo de instrucciones
  +-- conclusiones.txt       Hallazgos y conclusiones del ejercicio

DESCRIPCION DE LA PRUEBA
------------------------
  Servicio bajo prueba : POST https://fakestoreapi.com/auth/login
  Tipo de prueba       : Prueba de carga (Load Test)
  Objetivo de TPS      : >= 20 transacciones por segundo
  Duracion             : 5 minutos (300 segundos)
  Hilos virtuales      : 40 usuarios concurrentes
  Ramp-up              : 60 segundos
  Datos de entrada     : 5 usuarios parametrizados desde data/users.csv

CRITERIOS DE ACEPTACION (SLA)
------------------------------
  [1] Tiempo de respuesta maximo : 1,500 ms (1.5 segundos)
  [2] Tasa de error aceptable    : < 3% del total de peticiones
  [3] TPS minimo alcanzable      : >= 20 transacciones por segundo

VALIDACIONES IMPLEMENTADAS EN EL PLAN DE PRUEBA
------------------------------------------------
  - Assertion de duracion  : Marca como FALLIDA toda respuesta > 1,500ms
  - Assertion de codigo    : Verifica que el HTTP Status sea 200 OK
  - Assertion de contenido : Verifica que el cuerpo de respuesta contenga "token"

================================================================================
PASO A PASO: INSTALACION Y CONFIGURACION
================================================================================

PASO 1: Verificar Java instalado
---------------------------------
  Abrir una ventana de CMD o PowerShell y ejecutar:

    java -version

  Se debe mostrar una version >= 11.x.x
  Si no esta instalado, descargar desde: https://adoptium.net/

PASO 2: Instalar Apache JMeter 5.6.3
--------------------------------------
  a) Descargar el binario:
       https://archive.apache.org/dist/jmeter/binaries/apache-jmeter-5.6.3.zip

  b) Descomprimir en un directorio de su eleccion, por ejemplo:
       C:\tools\apache-jmeter-5.6.3\

  c) (Opcional) Agregar la variable de entorno JMETER_HOME:
       JMETER_HOME = C:\tools\apache-jmeter-5.6.3

PASO 3: Verificar instalacion de JMeter
-----------------------------------------
  Ejecutar desde CMD o PowerShell:

    C:\tools\apache-jmeter-5.6.3\bin\jmeter.bat --version

  Debe mostrar: Apache JMeter 5.6.3

PASO 4: Preparar el directorio de resultados
---------------------------------------------
  El directorio "results/" ya esta creado en el proyecto.
  Si se requiere limpiar resultados anteriores, eliminar el contenido de results/
  antes de cada ejecucion:

    del /Q "results\*.jtl"

================================================================================
PASO A PASO: EJECUCION DE LA PRUEBA
================================================================================

OPCION A: Ejecucion en modo NO-GUI (RECOMENDADO para pruebas de carga)
------------------------------------------------------------------------
  El modo no-GUI evita que la interfaz grafica consuma recursos y produce
  resultados mas precisos.

  PASO A.1: Abrir CMD o PowerShell como administrador

  PASO A.2: Navegar al directorio del proyecto:

    cd "c:\Users\duban.mejia\Documents\INFORMACION CLIENTES\Repositorios\qa\PerformancePichincha"

  PASO A.3: Limpiar resultados anteriores (opcional pero recomendado):

    del /Q results\*.jtl

  PASO A.4: Ejecutar la prueba:

    C:\tools\apache-jmeter-5.6.3\bin\jmeter.bat -n -t LoginTest.jmx -l results\resultado_final.jtl -e -o results\dashboard

  Parametros utilizados:
    -n             : Modo no-GUI (sin interfaz grafica)
    -t LoginTest.jmx  : Archivo del plan de prueba
    -l results\resultado_final.jtl : Archivo de log de resultados
    -e             : Generar reporte HTML al finalizar
    -o results\dashboard : Directorio del reporte HTML

  NOTA: El directorio results\dashboard debe estar VACIO o no existir.
  Si ya existe, eliminar su contenido antes de ejecutar:

    rmdir /S /Q results\dashboard

  PASO A.5: Esperar a que la prueba finalice (aproximadamente 5-6 minutos).
  Se mostrara el progreso en consola con estadisticas en tiempo real.

  PASO A.6: Al finalizar se mostrara un resumen similar a:
    summary = XXXX in XX:XX:XX = XX.X/s Avg: XXX Min: XX Max: XXXX Err: X (X.XX%)

OPCION B: Ejecucion en modo GUI (solo para validacion y depuracion)
--------------------------------------------------------------------
  ADVERTENCIA: El modo GUI NO debe usarse para pruebas de carga reales.
  Usar SOLO para verificar la configuracion del plan de prueba.

  PASO B.1: Abrir JMeter en modo GUI:

    C:\tools\apache-jmeter-5.6.3\bin\jmeter.bat

  PASO B.2: En el menu: File -> Open, seleccionar LoginTest.jmx

  PASO B.3: Verificar la configuracion de cada elemento del plan de prueba.

  PASO B.4: Para una prueba rapida de funcionalidad, reducir el numero de
  hilos (Thread Group) a 2 y el tiempo de duracion a 30 segundos.

  PASO B.5: Hacer clic en el boton "Start" (triangulo verde en la barra superior).

================================================================================
PASO A PASO: VERIFICACION DE RESULTADOS
================================================================================

PASO 5: Revisar el reporte HTML (generado automaticamente)
-----------------------------------------------------------
  Abrir en el navegador:

    results\dashboard\index.html

  El reporte incluye:
    - Grafica de TPS (Throughput) en el tiempo
    - Grafica de tiempos de respuesta (avg, P90, P95, P99)
    - Distribucion de codigos de respuesta HTTP
    - Tabla resumen por sampler

PASO 6: Verificar los criterios de aceptacion (SLA)
----------------------------------------------------
  En el reporte HTML o en el Aggregate Report, verificar:

  [1] TASA DE TRANSACCIONES (TPS):
      - Columna "Throughput" en Aggregate Report
      - ACEPTABLE si >= 20.0 req/s
      - Tambien visible en la grafica "Transactions per Second"

  [2] TIEMPO DE RESPUESTA:
      - Columna "Average" (promedio) y "99th pct" (percentil 99)
      - ACEPTABLE si Average <= 1,500ms y P99 <= 1,500ms
      - Las peticiones que superaron 1,500ms aparecen como FALLIDAS en el reporte
        (debido al Duration Assertion configurado)

  [3] TASA DE ERROR:
      - Columna "Error %" en Summary Report o Aggregate Report
      - ACEPTABLE si Error % < 3.00%
      - Los errores incluyen: timeouts, HTTP != 200, respuesta sin token

PASO 7: Revisar archivos de log de resultados (.jtl)
-----------------------------------------------------
  Los archivos JTL se pueden abrir en JMeter (modo GUI) cargandolos
  en cualquier Listener (Aggregate Report, Summary Report, etc.) mediante
  "Browse" -> seleccionar el .jtl.

  Tambien se puede generar un reporte HTML desde un .jtl existente:

    C:\tools\apache-jmeter-5.6.3\bin\jmeter.bat -g results\resultado_final.jtl -o results\dashboard2

================================================================================
NOTAS IMPORTANTES
================================================================================

  - Los datos del CSV (data/users.csv) corresponden a usuarios validos de
    fakestoreapi.com. Si la API cambia sus datos, actualizar el CSV.

  - fakestoreapi.com es una API publica de prueba. Los resultados pueden
    variar segun la conectividad de red y la carga del servidor externo.

  - El listener "View Results Tree" esta DESHABILITADO intencionalmente.
    Habilitarlo solo durante depuracion y NUNCA durante pruebas de carga,
    ya que consume mucha memoria.

  - Si el TPS objetivo no se alcanza, incrementar el numero de hilos en el
    Thread Group (valor recomendado: 50-60 hilos para redes lentas).

  - Para conexion desde redes corporativas con proxy, agregar en la
    ejecucion:
    -Dhttps.proxyHost=<proxy> -Dhttps.proxyPort=<puerto>

================================================================================
  Version del documento: 1.0 | Herramienta: Apache JMeter 5.6.3 | Java 11+
================================================================================
