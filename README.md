# Almacén – App Android

Aplicación Android para la gestión de un almacén logístico. Permite consultar y gestionar **productos** y **proveedores** a través de una API REST, registrar **incidencias** en el propio móvil (con foto) y ver la ubicación de los proveedores en un **mapa**.


## Funcionalidades

- **Productos** (desde la API): listado, detalle, alta, edición y borrado. Al dar de alta o editar se elige la ubicación del almacén (solo las libres) y el proveedor en desplegables.
- **Proveedores** (desde la API): listado, alta, edición y borrado, con evaluación de calidad en estrellas y ubicación elegida tocando el mapa.
- **Incidencias** (base de datos local, Room): CRUD completo de incidencias del almacén, que funciona sin conexión. Se puede adjuntar una foto hecha con la cámara.
- **Mapa de proveedores**: muestra un marcador por cada proveedor con ubicación.
- **Dos idiomas**: español (por defecto) e inglés.

## Tecnologías

| | |
|---|---|
| Lenguaje | Java |
| Arquitectura | MVP (Model-View-Presenter) |
| Consumo de la API | Retrofit 3 + Gson |
| Base de datos local | Room |
| Mapas | osmdroid (OpenStreetMap) |
| Carga de imágenes | Picasso |
| Android mínimo | 8.0 (API 26) |

## Requisitos

- **Android Studio** (versión reciente).
- Un **emulador** de Android 8.0 o superior. Se recomienda una imagen con *Google APIs* o *Google Play*.
- La **API del almacén** en funcionamiento: [almacen-backend-api](https://github.com/Gemma-Fernandez/almacen-backend-api) (Java 17 y MariaDB).

## Cómo ponerla en marcha

### 1. Descargar el repositorio

Con Git, desde una terminal:

```bash
git clone https://github.com/Gemma-Fernandez/almacen-android.git
```

También se puede descargar desde GitHub con **Code → Download ZIP**, o desde Android Studio con **File → New → Project from Version Control** pegando la URL del repositorio.

### 2. Arrancar la API

Seguir las instrucciones del README de [almacen-backend-api](https://github.com/Gemma-Fernandez/almacen-backend-api). En resumen:

1. Arrancar MariaDB y crear la base de datos `almacen_db`.
2. Desde la carpeta de la API, ejecutar `./mvnw spring-boot:run`.
3. Comprobar que responde en el navegador: `http://localhost:8080/api/v1/productos`

### 3. Abrir el proyecto en Android Studio

1. **File → Open** y seleccionar la carpeta `almacen-android`.
2. Esperar a que termine la sincronización de Gradle (la primera vez descarga las dependencias y puede tardar unos minutos).

### 4. Conectar la app con la API

La app se conecta a `http://localhost:8080/api/v1/` (constante `BASE_URL` en `util/Constants.java`). Para que el `localhost` del emulador llegue al ordenador hay que ejecutar, **con el emulador encendido**:

```bash
# macOS
~/Library/Android/sdk/platform-tools/adb reverse tcp:8080 tcp:8080

# Windows
%LOCALAPPDATA%\Android\Sdk\platform-tools\adb reverse tcp:8080 tcp:8080
```

Este comando se pierde al apagar el emulador, así que hay que repetirlo cada vez que se arranque.

**Alternativa sin `adb reverse`:** cambiar `BASE_URL` en `util/Constants.java` por `http://10.0.2.2:8080/api/v1/`, que es la dirección del ordenador vista desde el emulador.

### 5. Ejecutar

Seleccionar el emulador en la barra superior de Android Studio y pulsar **Run ▶**.

## Datos de prueba

- La app **no tiene pantalla para crear ubicaciones**. Se crean desde Postman con `POST /api/v1/ubicaciones`, por ejemplo:

  ```json
  {
    "codigoUbicacion": "PAS-01-A",
    "pasillo": 1,
    "altura": 1.5,
    "capacidadMaxima": 100,
    "ocupada": false
  }
  ```

- Cada ubicación solo puede tener **un producto**. La API la marca como ocupada al asignarla y la libera al cambiarla o borrar el producto.
- Para que un proveedor aparezca en el mapa necesita ubicación. Se elige tocando el mapa en su formulario.

## Estructura del proyecto

```
com.example.almacen.almacen_android
 ├─ adapter     Adaptadores de los RecyclerView
 ├─ api         Interfaz de Retrofit y creación del cliente
 ├─ contract    Contratos MVP (uno por pantalla)
 ├─ db          Base de datos Room y DAO
 ├─ domain      Clases del modelo de datos
 ├─ model       Capa Model de MVP (API y Room)
 ├─ presenter   Capa Presenter de MVP
 ├─ util        Constantes, adaptador de fechas y configuración del mapa
 └─ view        Activities (capa View de MVP)
```

## Notas

- **Mapas:** se usa **osmdroid** con mapas de OpenStreetMap en lugar de Google Maps o Mapbox, porque estos piden una tarjeta de crédito para obtener la clave. osmdroid no necesita cuenta ni clave.
- **Cámara en el emulador:** el emulador usa una cámara virtual. Para hacer fotos reales con la webcam del ordenador: *Device Manager → ⋮ → Edit → Camera → Back: Webcam0*.

## Problemas frecuentes

| Problema | Solución |
|---|---|
| "Error al conectar con el servidor" | Comprobar que la API está arrancada y repetir el `adb reverse`. |
| La lista de productos o proveedores sale vacía | La base de datos de la API no tiene datos: crearlos con Postman. |
| El mapa sale en gris | El emulador no tiene conexión a Internet. |

## Autora

Gemma Fernández 
