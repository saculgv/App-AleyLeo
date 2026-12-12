# Ale & Leo - Artesanías hechas a mano

App móvil de uso práctico y académico, desarrollada por Lucas Gajardo y Fabián Grez. Es un catálogo de artesanías hechas a mano con flujos de usuario y de administrador para Ale y Leo, los clientes del proyecto.

> Proyecto académico - Desarrollo de Aplicaciones Móviles, Duoc UC (2026)

## Qué incluye

El repositorio tiene dos partes que trabajan juntas:

- **Frontend:** app Android.
- **Backend:** servidor con API y base de datos MySQL.
- **APK:** `app-release.apk` en la raíz, para instalar la app sin compilarla.

## Funcionalidades

**Cliente**
- Registro e inicio de sesión, con validación de campos.
- Catálogo organizado por categorías (Cerámica, Textiles, Madera y Joyería).
- Detalle de producto con descripción, materiales, precio y stock disponible.
- Favoritos: agregar y quitar productos.
- Carro de compras: modificar cantidades (sin superar el stock) y ver el total.
- Solicitud de compra con pago simulado (validación de tarjeta de 16 dígitos).
- Historial de pedidos con su estado (GENERADA, RECIBIDA, EN PREPARACION, FINALIZADA).

**Administrador**
- Gestión de pedidos (cambio de estado).
- Gestión de stock.

## Tecnologías

| Parte | Tecnologías |
|---|---|
| Frontend | Kotlin, Jetpack Compose, arquitectura MVVM, Navigation Compose, Retrofit |
| Backend | Java, Spring Boot, Spring Security con JWT, JPA/Hibernate, Maven |
| Base de datos | MySQL |

## Estructura del repositorio

```
App-AleyLeo/
├── Backend/backend/          Servidor (Spring Boot)
├── Frontend/MyApplication/   App Android
├── app-release.apk           App lista para instalar
└── README.md
```

## Cómo ejecutar el proyecto

### Requisitos

- MySQL instalado y encendido en el puerto 3306, con el usuario `root`.
- Java 17 y Maven (o un IDE que los incluya).
- Android Studio, para ejecutar la app desde el código.

### 1. Backend

La contraseña de MySQL **no está en el código**: el backend la lee de la variable de entorno `DB_PASSWORD`.

1. Define la variable con tu propia contraseña de MySQL.

   Windows:
   ```
   setx DB_PASSWORD tu_contraseña
   ```
   Cierra y vuelve a abrir la terminal o el editor para que la tome.

   Mac / Linux:
   ```
   export DB_PASSWORD=tu_contraseña
   ```

2. Desde la carpeta `Backend/backend`, inicia el servidor:
   ```
   mvn spring-boot:run
   ```
   También puedes ejecutar la clase `BackendApplication` desde tu IDE.

3. El servidor queda en `http://localhost:8080`. La base de datos `aleyleo_db` y sus tablas se crean automáticamente la primera vez.

En `Backend/backend` hay además un archivo `database.sql` y una colección de Postman (`AleyLeo.postman_collection.json`) para probar los endpoints.

### 2. App Android

**Opción A: instalar el APK en el emulador.** Arrastra `app-release.apk` sobre un emulador de Android Studio con el backend ya encendido en el mismo computador.

> El APK incluido apunta a `http://10.0.2.2:8080/`, que es la dirección con la que el emulador accede al `localhost` del computador. Instalado en un teléfono físico **no podrá conectarse** al backend, salvo que se cambie la dirección (ver más abajo) y se genere un APK nuevo.

**Opción B: ejecutar desde el código.**
1. Abre la carpeta `Frontend/MyApplication` en Android Studio.
2. Espera a que Gradle sincronice.
3. Ejecuta la app en un emulador o en un teléfono conectado.

### Conexión entre la app y el backend

La dirección del servidor está en la constante `BASE_URL` de la clase `RetrofitClient`, dentro del package `network` de la app:

```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/"
```

- **Emulador de Android Studio:** dejar `10.0.2.2` (valor por defecto).
- **Teléfono físico:** reemplazar por la IP local del computador, por ejemplo `http://192.168.1.50:8080/`. El teléfono y el computador deben estar en la misma red Wi-Fi.

## Usuarios de prueba

- Administrador: `admin@aleyleo.cl` / `admin123`
- Cliente: puedes crear uno desde la pantalla de registro.

## Autores

- Lucas Gajardo - [@saculgv](https://github.com/saculgv)
- Fabián Grez - [@SuperiorGrez](https://github.com/SuperiorGrez)
