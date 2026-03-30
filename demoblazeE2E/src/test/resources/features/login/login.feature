# language: es
Característica: Inicio de sesión en DemoBlaze
  Como usuario registrado de DemoBlaze
  Quiero iniciar sesión en la plataforma
  Para acceder a mis funcionalidades personalizadas

  Antecedentes:
    Dado que el cliente está en la página principal de DemoBlaze

  @login @exitoso
  Escenario: Inicio de sesión exitoso con credenciales válidas
    Cuando el cliente inicia sesión con usuario "pruebaSofka" y contraseña "pruebaSofka123"
    Entonces el cliente debería ver su nombre de usuario en la barra de navegación

  @login @fallido
  Escenario: Inicio de sesión fallido con credenciales inválidas
    Cuando el cliente intenta iniciar sesión con usuario "usuarioinvalido" y contraseña "claveincorrecta"
    Entonces el cliente debería ver un mensaje de error de autenticación

