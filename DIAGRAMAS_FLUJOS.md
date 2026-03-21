# 🔄 DIAGRAMA DE FLUJOS Y ARQUITECTURA

## FLUJO 1: Navegación Principal

```
┌─────────────────┐
│   App Abre      │
│  (MainActivity) │
└────────┬────────┘
         │
    ┌────▼─────┐
    │  onCreate │
    └────┬─────┘
         │
    ┌────▼──────────────────────┐
    │  Muestra 2 botones:       │
    │  ┌──────────┐ ┌────────┐  │
    │  │   MEN    │ │ WOMEN  │  │
    │  └──────────┘ └────────┘  │
    └────┬──────────────┬────────┘
         │              │
    ┌────▼────┐     ┌───▼──────┐
    │   Click │     │   Click  │
    │   MEN   │     │  WOMEN   │
    └────┬────┘     └───┬──────┘
         │              │
    ┌────▼──────────────▼─────────┐
    │   startActivity(Intent)     │
    │   Abre MenActivity o        │
    │   WomenActivity             │
    └────┬───────────────┬────────┘
         │               │
    ┌────▼───┐      ┌───▼──────┐
    │ Men    │      │ Women    │
    │Activity│      │ Activity │
    └────────┘      └──────────┘
```

---

## FLUJO 2: Búsqueda en MenActivity

```
┌─────────────────────────┐
│ MenActivity onCreate()  │
└────────┬────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ 1. setContentView(R.layout.activity_men)
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ 2. inputSearchMen = findViewById() │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ 3. if (savedInstanceState != null)│
    │    → Restaurar texto anterior    │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ 4. btnBack.setOnClickListener()   │
    │    → finish() vuelve atrás        │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ Pantalla lista para usar         │
    │ Usuario ve buscador y logo       │
    └────────────────────────────────────┘
         │
         │ Usuario escribe algo
         │ (ej: "remeras")
         │
    ┌────▼──────────────────────────────┐
    │ inputSearchMen.text = "remeras"  │
    └────────────────────────────────────┘
```

---

## FLUJO 3: Rotar Pantalla (CRÍTICO) ⭐

```
┌─────────────────────────────┐
│ Usuario en MenActivity      │
│ Escrito: "pantalones"       │
└────────┬────────────────────┘
         │
         │ Usuario rota pantalla
         │
    ┌────▼──────────────────────────────┐
    │ Android detecta cambio de config  │
    │ (orientación: portrait → landscape)
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ onSaveInstanceState() se llama   │
    │ automáticamente                  │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ Bundle {                         │
    │   "key_search_text_men":         │
    │   "pantalones"                   │
    │ }                                │
    │ ← Se guarda en memoria           │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ MenActivity se DESTRUYE          │
    │ (se libera de memoria)           │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ MenActivity se RECREA            │
    │ onCreate() se llama con          │
    │ savedInstanceState (el Bundle)   │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ if (savedInstanceState != null) │
    │   String texto = getString()     │
    │   inputSearchMen.setText(texto) │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ inputSearchMen = "pantalones"   │
    │ ¡El texto vuelve! ✅             │
    └────────────────────────────────────┘
```

---

## FLUJO 4: Volver al Menú

```
┌─────────────────────────────┐
│ Usuario en MenActivity      │
│ Toca botón ATRÁS (btnBack)  │
└────────┬────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ btnBack.setOnClickListener()      │
    │ → finish() se ejecuta            │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ MenActivity se DESTRUYE          │
    │ (onDestroy() interno)            │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ Vuelve a MainActivity            │
    │ (que seguía en el stack)          │
    └────┬───────────────────────────────┘
         │
    ┌────▼──────────────────────────────┐
    │ Usuario ve menú con 2 botones   │
    │ ¡De nuevo en MainActivity! ✅     │
    └────────────────────────────────────┘
```

---

## ARQUITECTURA: Ciclo de Vida

```
                    ┌──────────────────────┐
                    │   onCreate()         │
                    │ - setContentView()   │
                    │ - findViewById()     │
                    │ - restaurar estado   │
                    └──────────┬───────────┘
                               │
                    ┌──────────▼───────────┐
                    │   onStart()          │
                    │ (Activity visible)   │
                    └──────────┬───────────┘
                               │
                    ┌──────────▼───────────┐
                    │   onResume()         │
                    │ (Activity enfocada)  │
                    └──────────┬───────────┘
                               │
                    ┌──────────▼───────────────────┐
                    │                              │
                    │ [Usuario interactúa]         │
                    │ - Escribe en EditText        │
                    │ - Toca botones              │
                    │                              │
                    └──────────┬───────────────────┘
                               │
        ┌──────────────────────┼──────────────────────┐
        │                      │                      │
    ┌───▼────────────┐    ┌───▼─────────────┐   ┌───▼──────────┐
    │ Rota Pantalla  │    │ Usuario atrás   │   │ App se cierra │
    └───┬────────────┘    └───┬─────────────┘   └───┬──────────┘
        │                     │                     │
    ┌───▼────────────────────►▼─────────────────────▼─────────┐
    │   onPause()                                              │
    │   (Activity no enfocada)                                │
    └───┬────────────────────┬───────────────────┬───────────┘
        │                    │                   │
    ┌───▼────────────────┐   │   ┌───────────────▼──────┐
    │ onSaveInstanceState(│   │   │ onStop()             │
    │    Bundle)         │   │   │ (Activity no visible)│
    │ ← Guarda texto     │   │   └──────┬────────────────┘
    └───┬────────────────┘   │         │
        │                    │         │
        └──────────┬─────────┘         │
                   │                   │
            ┌──────▼──────────────────────────┐
            │ onDestroy()                     │
            │ Activity se DESTRUYE            │
            └──────┬───────────────────────────┘
                   │
        ┌──────────▼─────────┐
        │ onCreate() llamado  │
        │ de nuevo (con       │
        │ savedInstanceState) │
        └─────────────────────┘
```

---

## ARQUITECTURA: Clases y Responsabilidades

```
┌──────────────────────────────────────────────────────────┐
│                    LORQ APP                              │
│  (Aplicación completa de catálogo de moda)               │
└──────────────────────────────────────────────────────────┘
                          │
              ┌───────────┼───────────┐
              │           │           │
    ┌─────────▼────────┐  │  ┌────────▼─────────┐
    │  MainActivity    │  │  │  MenActivity    │
    ├─────────────────┤  │  ├────────────────┤
    │ - Menú principal│  │  │ - Búsqueda     │
    │ - 2 botones     │  │  │ - Buscador:    │
    │ - Íconos (perfil│  │  │   inputSearchM │
    │   carrito, menú)│  │  │ - Botón atrás  │
    │ - Navega a Men  │  │  │ - Estado guard │
    │   o Women       │  │  │   en onSave    │
    └─────────────────┘  │  └────────────────┘
                         │
                  ┌──────▼──────────┐
                  │  WomenActivity  │
                  ├─────────────────┤
                  │ - Búsqueda      │
                  │ - Buscador:     │
                  │   inputSearchW  │
                  │ - Botón atrás   │
                  │ - Estado guard  │
                  │   en onSave     │
                  └─────────────────┘

        Cada Activity:
        - Independiente
        - Gestiona su propio estado
        - Hereda de AppCompatActivity
```

---

## ESTADO: onSaveInstanceState()

```
┌─────────────────────────────────────────┐
│ onSaveInstanceState(Bundle outState)    │
│                                         │
│ Se llama ANTES de que Activity se       │
│ destruya por cambios de configuración   │
│                                         │
│ Parámetro: Bundle outState              │
│   - Bundle es como un Map<String, Any> │
│   - Clave: "key_search_text_men"       │
│   - Valor: "pantalones" (String)       │
│                                         │
│ Código:                                 │
│ override fun onSaveInstanceState(       │
│     outState: Bundle                    │
│ ) {                                     │
│     super.onSaveInstanceState(outState) │
│     outState.putString(                 │
│         "key_search_text_men",          │
│         inputSearchMen.text.toString()  │
│     )                                   │
│ }                                       │
│                                         │
│ Resultado:                              │
│ Bundle guardado en memoria temporal     │
│ Se pasa a onCreate() en la siguiente    │
│ creación de la Activity                │
└─────────────────────────────────────────┘
```

---

## COMPARACIÓN: Con vs Sin onSaveInstanceState()

```
┌─────────────────────────────────────────┐
│   SIN onSaveInstanceState()             │
│   (❌ No guardar estado)                │
└─────────────────────────────────────────┘
       Usuario escribe "remeras"
              ↓
       Rota pantalla
              ↓
       Activity se destruye
       ❌ NADA SE GUARDA
              ↓
       Activity se recrea
       EditText vacío
              ↓
       Usuario ve: ""
       ❌ USUARIO ENFADADO


┌─────────────────────────────────────────┐
│   CON onSaveInstanceState()             │
│   (✅ Guardar estado)                   │
└─────────────────────────────────────────┘
       Usuario escribe "remeras"
              ↓
       Rota pantalla
              ↓
       onSaveInstanceState() → Guarda Bundle
       Activity se destruye
       ✅ ESTADO GUARDADO
              ↓
       Activity se recrea
       onCreate(savedInstanceState)
              ↓
       Restaura: inputSearchMen.setText("remeras")
              ↓
       Usuario ve: "remeras"
       ✅ USUARIO FELIZ
```

---

## TIEMPO ESTIMADO

```
onCreate() + onResume()
└─ ~500ms

Rotación:
├─ onPause()           ~100ms
├─ onSaveInstanceState()  ~50ms
├─ onDestroy()         ~100ms
├─ onCreate()          ~500ms
├─ onStart()           ~100ms
└─ onResume()          ~100ms
  = ~950ms total (menos de 1 segundo)
```

---

## REQUISITO CRÍTICO PARA PRESENTACIÓN ⭐

```
┌──────────────────────────────────────┐
│ DEMOSTRACIÓN EN VIVO:                │
│                                      │
│ 1. Usuario abre app                 │
│ 2. Toca MEN                          │
│ 3. Escribe "pantalones"              │
│ 4. Rota pantalla 3 veces             │
│ 5. Cada vez: el texto persiste ✅    │
│                                      │
│ Si esto FALLA:                       │
│ ❌ Criterio de Demo NO ACREDITADO    │
│ ❌ Pierden 25% de la calificación    │
│                                      │
│ Si esto FUNCIONA:                    │
│ ✅ Criterio de Demo ACREDITADO       │
│ ✅ 25% de la calificación ganada    │
└──────────────────────────────────────┘
```


