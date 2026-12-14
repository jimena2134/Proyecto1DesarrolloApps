# QHambron

## Descripción del proyecto

QHambron es una aplicación móvil que permite a los usuarios registrar y organizar restaurantes y lugares de comida que hayan visitado o que les gustaría conocer.

La idea del proyecto es facilitar que las personas puedan guardar información de diferentes establecimientos, ya que muchas veces encontramos lugares interesantes para comer, pero después olvidamos sus nombres o ubicaciones.

Por medio de la aplicación, los usuarios pueden crear una lista personal de restaurantes, consultar su información, llevar un control de los lugares visitados y los que tienen pendientes, y conservar sus datos gracias a una base de datos local.

## Integrantes

- Diana Gómez Alvarado
- Jimena Acosta

## Video demostrativo

🎥 **Enlace al video:** https://drive.google.com/file/d/1WOqgbCTdIZpBMOBUbdn-EhftDLhHTf26/view?usp=sharing

En el video se muestra la aplicación en funcionamiento y se explican las funcionalidades desarrolladas hasta la Tarea 6.

## Organización del trabajo

### Etapa inicial

- **Jimena Acosta:** Encargada del diseño de los mockups de las pantallas de la aplicación, considerando buenas prácticas de UX y manteniendo una interfaz sencilla y consistente.
- **Diana Gómez Alvarado:** Encargada de la documentación del proyecto, incluyendo la descripción, objetivos, funcionalidades y organización del README.

### Tarea 6 – Funcionalidad completa con base de datos

- **Jimena Acosta:** Implementación de la base de datos con Room (entidad, DAO, base de datos, repositorio y ViewModel), creación y actualización de restaurantes, lista, búsqueda y filtros.
- **Diana Gómez Alvarado:** Consulta detallada de restaurantes desde la base de datos, eliminación de restaurantes, comprobación de los diálogos de confirmación y actualización del README.

## Objetivo del proyecto

Desarrollar una aplicación móvil que permita registrar, organizar y consultar lugares de comida de manera sencilla, utilizando diferentes funcionalidades que faciliten el manejo de la información.

## Estado del proyecto (Tarea 6)

### Funcionalidades completadas

- **Pantalla de inicio** con acceso para agregar un lugar y navegación hacia la lista.
- **Crear restaurantes:** formulario con nombre, tipo de comida, provincia, descripción, rango de precio, calificación y estado, con validaciones.
- **Consultar restaurantes:** pantalla de detalle que carga la información desde la base de datos por medio del ID del restaurante.
- **Actualizar restaurantes:** edición de la información con diálogo de confirmación antes de guardar los cambios.
- **Eliminar restaurantes:** eliminación con diálogo de confirmación; el registro solo se elimina si el usuario confirma la acción.
- **Lista de restaurantes** que se actualiza automáticamente después de registrar, modificar o eliminar un lugar.
- **Búsqueda por nombre** y selección de un restaurante para consultarlo y editarlo.
- **Filtros** por tipo de comida, provincia y estado (Visitado / Quiero visitar).
- **Persistencia de datos:** la información se conserva al cerrar y volver a abrir la aplicación.
- **Pantalla de ubicación** con dos modos: ver ubicación y seleccionar ubicación (diseño preparado).
- **Textos en español e inglés** mediante `strings.xml`.

### Funcionalidades pendientes

Las siguientes funcionalidades forman parte de la propuesta inicial del proyecto, 
pero no se implementaron en esta etapa porque  no se  desarrollaron en las prácticas semanales del curso. 
Se decidió no incorporarlas antes de verlas en clase, para no agregar funcionalidades que no siguieran la forma de trabajo vista en el curso. 
Se mantienen como pendientes para una próxima entrega.

- **Cámara y galería:** los botones "Tomar foto" y "Seleccionar de galería" están en la pantalla, pero todavía no abren la cámara ni la galería.
- **Carrusel de fotografías** en la pantalla de detalle (actualmente se muestra una imagen por defecto).
- **Mapa real:** la pantalla de mapa está diseñada con un marcador de ejemplo, pero aún no se integra un servicio de mapas.
- **Selección de ubicación desde el formulario:** el botón "Seleccionar ubicación" todavía no abre la pantalla del mapa.

## Implementación de la base de datos Room

Para almacenar la información de forma permanente se utilizó **Room**, la librería de persistencia de Android basada en SQLite. Antes de esta tarea los datos se guardaban temporalmente en memoria y se perdían al cerrar la aplicación.

### Componentes

| Archivo | Descripción |
|---|---|
| `RestaurantEntity.kt` | Representa la tabla `restaurants` de la base de datos. Incluye funciones para convertir entre la entidad y el modelo `Restaurant`. |
| `IRestaurantDao.kt` | Define las operaciones de acceso a datos: consultar todos los restaurantes, consultar por ID, insertar, actualizar y eliminar. |
| `AppDatabase.kt` | Configura la base de datos local `qhambron_database`. |
| `IRestaurantRepository.kt` | Define las operaciones que la aplicación puede realizar con los restaurantes. |
| `RestaurantRepositoryImpl.kt` | Implementa el repositorio y se comunica con Room por medio del DAO. |
| `RestaurantViewModel.kt` | Comunica las pantallas con el repositorio. |

### Funcionamiento

- La lista de restaurantes se obtiene mediante un `Flow`, por lo que se actualiza automáticamente cuando cambia la información en la base de datos.
- Las operaciones de consulta, inserción, actualización y eliminación se ejecutan con funciones `suspend` y corrutinas (`lifecycleScope`), para no bloquear la interfaz.
- La pantalla de detalle recibe únicamente el ID del restaurante y consulta sus datos en la base de datos. Además, vuelve a cargarlos al regresar de la pantalla de edición, para mostrar siempre la información actualizada.
- Los datos se almacenan **localmente en cada dispositivo**; no se sincronizan entre dispositivos.

## Funcionalidades principales

### 1. CRUD de lugares de comida

La aplicación permite que los usuarios administren los restaurantes y establecimientos que deseen guardar.

- **Crear:** Agregar nuevos lugares de comida.
- **Consultar:** Ver la información de los establecimientos registrados.
- **Actualizar:** Modificar los datos de un lugar.
- **Eliminar:** Borrar establecimientos que ya no se quieran mantener en la lista.

Cada registro incluye información como el nombre, tipo de comida, provincia, descripción, rango de precio, calificación y estado. La fotografía y la ubicación están contempladas en el modelo y forman parte de las funcionalidades pendientes.

### 2. Lista con filtros personalizados

QHambron cuenta con una lista donde se muestran todos los establecimientos registrados por el usuario, con búsqueda por nombre y los siguientes filtros:

- **Tipo de comida:** Hamburguesas, pizza, comida típica, cafeterías, postres, entre otros.
- **Provincia:** Permite buscar lugares según la provincia donde se encuentran.
- **Estado:**
  - **Visitado:** Lugares de comida que el usuario ya ha conocido.
  - **Quiero visitar:** Lugares que el usuario desea conocer en el futuro.

### 3. Acceso a cámara o galería *(pendiente)*

La aplicación permitirá agregar hasta cinco fotografías por lugar, ya sea tomando imágenes con la cámara o seleccionándolas desde la galería. Estas fotografías podrán visualizarse en la pantalla de detalle mediante un carrusel de imágenes.

### 4. Ventanas Dialog

Se utilizan ventanas emergentes para confirmar acciones importantes:

- **Eliminar un restaurante:** se muestra el mensaje "¿Eliminar lugar?" con el nombre del restaurante. El usuario puede **Cancelar** (mantener el registro) o **Eliminar** (confirmar la acción).
- **Actualizar un restaurante:** se solicita confirmación antes de guardar los cambios.

Esto evita que se elimine o modifique información por accidente.

### 5. Mapa de ubicaciones *(parcialmente implementado)*

La pantalla de mapa ya cuenta con su diseño y con dos modos de uso:

- **Ver ubicación:** muestra el nombre del restaurante y su dirección.
- **Seleccionar ubicación:** permite confirmar la ubicación de un lugar.

La integración con un servicio de mapas real y el guardado de coordenadas desde el formulario están pendientes.

## Funcionamiento de la aplicación

Al ingresar a QHambron, el usuario encuentra una pantalla de inicio desde la cual puede agregar un nuevo lugar o acceder a la lista de establecimientos registrados.

Desde la lista puede agregar nuevos establecimientos, buscar por nombre, aplicar filtros y seleccionar un lugar para consultar su información completa.

Desde la pantalla de detalle puede ver la ubicación, editar el lugar o eliminarlo. Toda la información queda almacenada localmente en el dispositivo mediante Room.

## Alcance

QHambron es una aplicación móvil de uso personal, donde cada usuario administra sus propios lugares de comida.

Los establecimientos registrados se almacenan localmente y no se comparten con otros usuarios.

La aplicación no incluye funciones de pedidos, reservaciones, pagos, comentarios públicos ni interacción entre usuarios.

## Pantallas de la aplicación

1. **Inicio:** Pantalla principal. Permite agregar un nuevo lugar y navegar hacia la lista de establecimientos.
2. **Lista de lugares:** Muestra los restaurantes registrados, con búsqueda y filtros.
3. **Detalle del lugar:** Muestra la información completa de un establecimiento y permite ver su ubicación, editarlo o eliminarlo.
4. **Agregar lugar:** Formulario para registrar nuevos establecimientos.
5. **Editar lugar:** Utiliza el mismo formulario en modo edición para modificar un establecimiento registrado.
6. **Mapa:** Pantalla para ver o seleccionar la ubicación de un establecimiento.

Además, se utiliza un **Dialog de confirmación** al eliminar y al actualizar un establecimiento.

## Tecnologías utilizadas

- **Android Studio:** Entorno de desarrollo.
- **Kotlin:** Lenguaje de programación.
- **Room:** Base de datos local para almacenar los restaurantes.
- **Corrutinas y Flow:** Para ejecutar las operaciones de la base de datos sin bloquear la interfaz.
- **ViewModel y patrón repositorio:** Para separar la lógica de datos de las pantallas.
- **Material Components:** Botones, tarjetas y elementos visuales.
- **GitHub:** Control de versiones y administración de cambios mediante ramas y Pull Requests.

## Flujo de trabajo en GitHub

1. Se crea la rama `Dev` a partir de `main`.
2. Cada integrante trabaja en su propia rama a partir de `Dev` y actualiza constantemente su rama con los cambios de `Dev`.
3. Cada integrante realiza un Pull Request de su rama hacia `Dev`, que es aprobado por la compañera.
4. Al finalizar la tarea, se realiza un Pull Request de `Dev` hacia `main`, con el profesor como revisor.

## Mockups

Los mockups de QHambron representan el diseño de las pantallas de la aplicación. Fueron elaborados considerando buenas prácticas de experiencia de usuario (UX), buscando una interfaz minimalista, intuitiva y fácil de utilizar.

Se utilizó una paleta de colores cálidos, principalmente naranja y coral, acompañados de tonos beige, amarillo y verde suave.

Los mockups se encuentran en la carpeta `MockupsQhambron` del repositorio.