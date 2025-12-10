📱 PulseNow – Noticias en Tiempo Real (Chile + Mundo)

[![Android](https://img.shields.io/badge/Android-7.0+-3DDC84?logo=android&logoColor=white)](#)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?logo=kotlin&logoColor=white)](#)
[![AGP](https://img.shields.io/badge/AGP-8.13.1-4285F4?logo=android)](#)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-Material3-4285F4?logo=jetpackcompose&logoColor=white)](#)
[![Retrofit](https://img.shields.io/badge/Retrofit-2.11-009688)](#)
[![License](https://img.shields.io/badge/License-MIT-blue)](#)

App Android 100% Jetpack Compose que consume WorldNewsAPI para mostrar titulares en español, priorizando Chile y complementando con noticias internacionales. Arquitectura MVVM con Repository, LiveData (bridge) y coroutines.

🌎 Descripción general
- Feed unificado Chile + Internacional (se filtra `source_country=cl` para evitar duplicados).
- UI Jetpack Compose con tarjetas animadas, placeholders y formato relativo (“hace X min”).
- Pull-to-refresh con Accompanist, loader visible y mensajes de error/estado.
- Detalle de noticia en Compose + Chrome Custom Tabs + botón compartir.

✨ Features clave
- MVVM + Repository + LiveData → Compose (observeAsState).
- Jetpack Compose Material 3, Accompanist SwipeRefresh, Coil Compose.
- Navegación de detalle via intent + Custom Tabs para la fuente original.
- Share sheet nativo y validación de conectividad.

🧱 Arquitectura y paquetes
```
com.example.pulsenow
├─ data/
│  ├─ model/ (Article, WorldNewsResponse, enums)
│  ├─ network/ (RetrofitClient, ApiService)
│  └─ repository/ (NewsRepository: combina Chile + internacional)
├─ ui/news/
│  ├─ compose/ (NewsScreen, Theme, chips/cards)
│  ├─ NewsActivity (host Compose)
│  ├─ NewsDetailActivity (Compose detalle)
│  ├─ NewsViewModel + Factory
│  ├─ DateFormatters.kt (tiempo relativo)
│  └─ NewsActions.kt (Custom Tab, share)
└─ utils/ (NetworkUtils)
```

🔗 APIs y endpoints
- Base URL: `https://api.worldnewsapi.com/`
- Header requerido: `x-api-key: <TU_API_KEY>`
- Chile (es): `GET /search-news?language=es&source-country=cl&number=20&sort=publish-time`
- Internacional (es): `GET /search-news?language=es&number=20&sort=publish-time` (en repo se excluye `source_country=cl`)

🔐 API key (obligatoria)
1) Crea tu llave en https://www.worldnewsapi.com/  
2) Reemplaza `API_KEY` en `data/network/RetrofitClient.kt`.  
3) Producción: usa `local.properties`/`BuildConfig` y no la publiques.

🛠️ Stack técnico
- Kotlin 2.0.21, AGP 8.13.1, minSdk 24 / targetSdk 36
- Jetpack Compose BOM 2024.10.01, Material 3, Accompanist SwipeRefresh
- Coil Compose para imágenes, Custom Tabs para abrir la fuente
- Retrofit + Gson + OkHttp Logging
- Coroutines (core + android), LiveData, ViewModel

🚀 Flujo de datos (simplificado)
1) `MainActivity` redirige a `NewsActivity`.  
2) `NewsViewModel` pide al `NewsRepository` Chile + Internacional.  
3) `NewsRepository` llama WorldNewsAPI, mapea a `Article` y combina.  
4) LiveData → Compose (`NewsScreen`) renderiza lista; “Ver más” abre Custom Tab; botón comparte.

▶️ Cómo ejecutar
1) Abrir en Android Studio Hedgehog+ (JDK 11).  
2) Colocar tu API key en `RetrofitClient.API_KEY`.  
3) Sincronizar Gradle y ejecutar en emulador/dispositivo (Android 7.0+).  
4) Validar feed, pull-to-refresh y que “Ver más” abra en Custom Tab.

✅ QA rápido (manual)
- Con internet: lista muestra Chile + Internacional y el loader se oculta.  
- Sin internet: toast “Sin conexión”.  
- Error de API: muestra mensaje y no crashea.  
- “Ver más” abre navegador con la URL de la nota.

📌 Próximas mejoras sugeridas
- Conectar SwipeRefreshLayout al reload del ViewModel.
- Paginación y caché local (Room/DataStore).
- Filtros por categoría y búsqueda.
- Dark mode y estado vacío con ilustración.

✨ Autor
Giorgio Interdonato Palacios — GitHub: @DonGeeo87