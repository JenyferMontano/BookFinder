# LABORATORIO BOOKFINDER

Este proyecto es una aplicación de Android desarrollada para el curso de **DISPOSITIVOS MOVILES**, correspondiente al **I CICLO 2026**.

## Descripción
**BookFinder** es una herramienta que permite a los usuarios buscar libros utilizando la **Google Books API**. La aplicación ofrece una interfaz intuitiva para explorar una amplia base de datos de libros, visualizando detalles como títulos, autores y portadas.

## Tecnologías Utilizadas
La aplicación ha sido desarrollada siguiendo las mejores prácticas de desarrollo en Android:

*   **Lenguaje:** Kotlin
*   **Arquitectura:** MVVM (Model-View-ViewModel)
*   **Networking:** [Retrofit](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson) para el consumo de la API de Google Books.
*   **Concurrencia:** Kotlin Coroutines para operaciones asíncronas.
*   **UI/Diseño:** Material Design 3, RecyclerView y ViewBinding.
*   **Carga de Imágenes:** [Glide](https://github.com/bumptech/glide) para la gestión eficiente de imágenes.
*   **Componentes de Arquitectura:** ViewModel y LiveData para la gestión del estado de la UI.

## Requisitos
Para ejecutar este proyecto, necesitarás:
1.  Android Studio (versión reciente).
2.  Una **API Key** de Google Books configurada en el archivo `local.properties` como `GOOGLE_BOOKS_API_KEY`.

## Configuración
1.  Clona el repositorio.
2.  Añade tu clave de API en `local.properties`:
    ```properties
    GOOGLE_BOOKS_API_KEY=TU_API_KEY_AQUI
    ```
3.  Sincroniza el proyecto con Gradle y ejecútalo en un emulador o dispositivo físico.
