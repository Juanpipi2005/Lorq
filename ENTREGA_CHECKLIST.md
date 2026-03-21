# Guia rapida para entender el proyecto Lorq

## Objetivo
Entender que hace cada clase, layout y archivo de configuracion para poder explicarlo con seguridad en la exposicion.

## Ruta de estudio (orden recomendado)
- [ ] 1. `app/src/main/AndroidManifest.xml`
- [ ] 2. `app/src/main/java/com/stivenlopera/lorq2/MainActivity.kt`
- [ ] 3. `app/src/main/res/layout/activity_main.xml`
- [ ] 4. `app/src/main/java/com/stivenlopera/lorq2/MenActivity.kt`
- [ ] 5. `app/src/main/res/layout/activity_men.xml`
- [ ] 6. `app/src/main/java/com/stivenlopera/lorq2/WomenActivity.kt`
- [ ] 7. `app/src/main/res/layout/activity_women.xml`
- [ ] 8. `app/src/main/res/values/strings.xml`, `colors.xml`, `themes.xml`
- [ ] 9. `app/build.gradle.kts`

## Que debes poder explicar de cada archivo

### 1) AndroidManifest
- Declara las pantallas (Activities) de la app.
- Define cual Activity es la pantalla inicial (`MainActivity` con `MAIN/LAUNCHER`).
- Aplica nombre de app y tema global.

### 2) MainActivity.kt
- Es la pantalla Home.
- En `onCreate` carga `activity_main`.
- Escucha los botones `btnMen` y `btnWomen`.
- Navega con `Intent` a `MenActivity` o `WomenActivity`.

### 3) activity_main.xml
- Define la interfaz del Home (logo, buscador, botones MEN/WOMEN, footer).
- Cada `id` se conecta desde Kotlin con `findViewById`.

### 4) MenActivity.kt
- Carga `activity_men`.
- Boton volver: llama `finish()` para regresar al Home.
- Guarda/restaura texto del buscador en rotacion con `onSaveInstanceState`.

### 5) activity_men.xml
- Estructura visual del catalogo MEN.
- Tiene buscador, banner, chip MEN y grid 2x2 de imagenes.

### 6) WomenActivity.kt
- Mismo patron que MenActivity.
- Carga `activity_women`, back con `finish()`.
- Guarda/restaura texto del buscador en rotacion.

### 7) activity_women.xml
- Misma estructura visual de MEN.
- Mantiene espacios de imagen con placeholders.

### 8) values (strings/colors/themes)
- `strings.xml`: todos los textos de la app.
- `colors.xml`: paleta visual.
- `themes.xml`: estilo global (`Theme.Lorq`).

### 9) app/build.gradle.kts
- Config de Android: `compileSdk`, `minSdk`, `targetSdk`.
- `applicationId` y dependencias (`appcompat`, `material`, etc).

## Flujo tecnico que debes dominar
1. Usuario abre app -> entra a `MainActivity`.
2. Pulsa MEN/WOMEN -> se crea `Intent` y abre nueva Activity.
3. En catalogo pulsa volver -> `finish()` cierra Activity actual.
4. Al rotar en MEN/WOMEN, el texto del buscador se conserva por `savedInstanceState`.

## Preguntas que te pueden hacer (y que debes responder)
- Que problema resuelve la app y para quien?
- Por que separar en Activities y no todo en una sola?
- Como funciona la navegacion?
- Como se conserva el estado en rotacion?
- Donde estan textos, colores y estilos?

## Verificacion final antes de exponer
- [ ] Compila con `assembleDebug`.
- [ ] Demo: Home -> MEN -> volver -> WOMEN -> volver.
- [ ] En MEN/WOMEN: escribir en buscador, rotar y verificar que no se pierde el texto.
- [ ] Todos los integrantes pueden explicar al menos 1 Activity + 1 layout.

