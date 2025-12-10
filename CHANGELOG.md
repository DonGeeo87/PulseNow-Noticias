# 📜 Changelog

## v1.0.0 — 2025-02-22
**Highlights**
- 🚀 App 100% Jetpack Compose con feed Chile + Internacional (WorldNewsAPI) y formato relativo “hace X”.
- 📰 Tarjetas animadas con placeholders, pull-to-refresh (Accompanist) y estados vacíos/errores claros.
- 🔎 Pantalla de detalle en Compose + Chrome Custom Tabs + botón de compartir.
- 🧩 Arquitectura MVVM + Repository, LiveData → Compose, Retrofit + coroutines + Coil Compose.
- 🎨 Tema light/dark con Material 3 y chips de origen (Chile/Internacional).

**Fixed**
- ✅ Manejo de errores y conectividad para evitar crashes sin red.

**Notes**
- 🔐 Define `API_KEY` en `data/network/RetrofitClient.kt` o muévela a `BuildConfig/local.properties` para producción.
# Changelog

## v1.0.0 — 2025-02-22
### Added
- App PulseNow 100% Jetpack Compose con feed Chile + Internacional vía WorldNewsAPI.
- Pantalla principal con tarjetas animadas, pull-to-refresh (Accompanist) y formato relativo de tiempo.
- Pantalla de detalle en Compose con Chrome Custom Tabs y botón de compartir.
- Arquitectura MVVM + Repository, LiveData bridge hacia Compose, Retrofit + coroutines + Coil Compose.
- Tema light/dark con Material 3 y chips de origen (Chile/Internacional).

### Fixed
- Mensajes de error y manejo de conectividad para evitar crash en ausencia de red.

### Notes
- Requiere definir `API_KEY` en `data/network/RetrofitClient.kt` (o mover a `BuildConfig/local.properties` para producción).

