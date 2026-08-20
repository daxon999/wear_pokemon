# wearpokemon

## Datos del Proyecto
* **Nombre del Proyecto:** wearpokemon
* **Alumnos:**
    * Jose Maria Canuto Reyes
    * Jose Alessandro Lopez Hernandez
    * Harold Krishna Perez Camacho
    * Luis Eduardo Sosa Avila

## Descripción
`wearpokemon` es una aplicación para dispositivos Wear OS diseñada para los entusiastas de Pokémon. La aplicación permite a los usuarios descubrir Pokémon de manera aleatoria, mostrando información clave como su ID oficial, nombre, tipos y su ilustración oficial. Todo esto bajo una interfaz temática inspirada en una Pokéball, optimizada para pantallas circulares de relojes inteligentes.

## Tecnologías Utilizadas
* **Lenguaje:** Kotlin
* **UI Framework:** Jetpack Compose for Wear OS
* **Arquitectura:** MVVM (Model-View-ViewModel)
* **Networking:** Retrofit 2 & OkHttp 3
* **JSON Parsing:** Gson
* **Image Loading:** Coil (con soporte para bypass de certificados SSL)
* **Dependency Management:** Gradle (Kotlin DSL) with Version Catalogs

## API Utilizada
* **PokeAPI:** [https://pokeapi.co/](https://pokeapi.co/) - Se utilizan los endpoints `pokemon/{id}` para obtener detalles y arte oficial.

## Instrucciones de Ejecución
1. **Clonar el repositorio:** `git clone https://github.com/daxon999/wear_pokemon.git`
2. **Abrir en Android Studio:** Importar el proyecto utilizando Android Studio (versión Ladybug o superior recomendada).
3. **Sincronizar Gradle:** Asegurarse de que la sincronización de Gradle finalice correctamente.
4. **Configurar Emulador/Reloj:** Utilizar un emulador de Wear OS (preferiblemente redondo) con API 30 o superior.
5. **Ejecutar:** Presionar el botón "Run" y seleccionar el dispositivo Wear OS.
6. **Uso:** Presiona el botón "ALEATORIO" para cargar un nuevo Pokémon.

## Capturas de Pantalla
A continuación se muestra el funcionamiento de la aplicación en un emulador de Wear OS y la captura de las instrucciones dadas a la ia:

| Captura de IA | Interfaz Inicial | Interfaz en Ejecucion |
| :---: | :---: | :---: |
| ![Inicio](screenshots/captura_inicio.png) | ![Pokémon](screenshots/captura_pokemon.png) | ![Detalle](screenshots/captura_detalle.png) |

---
