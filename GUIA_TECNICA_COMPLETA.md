# 📱 GUÍA COMPLETA - PROYECTO LORQ

## 📋 ESTRUCTURA DEL PROYECTO

```
Lorq2 (Nombre físico, pero la app se llama "Lorq")
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/stivenlopera/lorq2/
│   │       │   ├── MainActivity.kt          → Pantalla principal (menú)
│   │       │   ├── MenActivity.kt           → Pantalla de catálogo hombres
│   │       │   └── WomenActivity.kt         → Pantalla de catálogo mujeres
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml    → UI del menú
│   │       │   │   ├── activity_men.xml     → UI catálogo hombres
│   │       │   │   └── activity_women.xml   → UI catálogo mujeres
│   │       │   ├── values/
│   │       │   │   ├── strings.xml          → Textos de la app
│   │       │   │   ├── colors.xml           → Colores
│   │       │   │   └── themes.xml           → Temas
│   │       │   └── drawable/                → Íconos y recursos gráficos
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
└── build.gradle.kts (raíz)
```

---

## 🔍 ANÁLISIS DE CADA CLASE

### 1️⃣ **MainActivity.kt** - Pantalla Principal (Menú)
**Responsabilidad:** Mostrar botones para acceder a Men y Women  
**Componentes:**
- `btnMen` → Abre MenActivity
- `btnWomen` → Abre WomenActivity
- Íconos de usuario (perfil), carrito, menú

**Flujo:**
```
Usuario abre app
        ↓
MainActivity se crea → onCreate() ejecuta
        ↓
Muestra 2 botones (MEN, WOMEN)
        ↓
Usuario toca MEN → Intent abre MenActivity
Usuario toca WOMEN → Intent abre WomenActivity
```

**Código clave:**
```kotlin
val btnMen = findViewById<Button>(R.id.btnMen)
btnMen.setOnClickListener {
    val intent = Intent(this, MenActivity::class.java)
    startActivity(intent)
}
```

---

### 2️⃣ **MenActivity.kt** - Catálogo Hombres
**Responsabilidad:** Mostrar búsqueda de productos para hombres  
**Componentes:**
- `inputSearchMen` (EditText) → Campo de búsqueda
- `btnBack` (ImageButton) → Botón para volver al menú
- Logo y barra de búsqueda

**Gestión de Estado (¡IMPORTANTE!):**
```kotlin
// Cuando el usuario escribe algo y rota la pantalla:
1. onSaveInstanceState() se llama automáticamente
2. Guarda el texto en un Bundle:
   outState.putString("key_search_text_men", inputSearchMen.text.toString())

3. Se destruye y recrea la Activity
4. onCreate() se llama de nuevo con el savedInstanceState
5. Restaura el texto:
   if (savedInstanceState != null) {
       val savedText = savedInstanceState.getString("key_search_text_men", "")
       inputSearchMen.setText(savedText)
   }
```

**Flujo:**
```
Usuario abre MenActivity
        ↓
onCreate() → Restaura texto si existe
        ↓
Muestra búsqueda y logo "Lorq"
        ↓
Usuario escribe → texto en inputSearchMen
        ↓
Usuario rota pantalla → se guarda automáticamente
        ↓
onCreate() se llama de nuevo → texto se restaura ✅
```

---

### 3️⃣ **WomenActivity.kt** - Catálogo Mujeres
**Responsabilidad:** Igual a MenActivity pero para mujeres  
**Componentes:** Idénticos, solo con IDs y claves diferentes
- `inputSearchWomen` (EditText)
- `btnBack` (ImageButton)

**Diferencia:** Usa `KEY_SEARCH_TEXT = "key_search_text_women"`

---

## 🎨 ARCHIVOS XML (Layouts)

### activity_main.xml
- ScrollView envolvente
- ConstraintLayout para organizar
- 2 botones principales: MEN y WOMEN
- Íconos arriba (menú, perfil, carrito)

### activity_men.xml
- ScrollView envolvente
- Botón "atrás" (btnBack) para regresar
- Logo "Lorq"
- Barra de búsqueda con EditText (inputSearchMen)
- Espacio para mostrar productos/imágenes

### activity_women.xml
- Idéntica a activity_men.xml pero con inputSearchWomen

---

## ✅ CORRECCIONES APLICADAS

### ❌ Error 1: Pérdida de texto al rotar (AHORA ARREGLADO)
**Problema:** El código original usaba:
```kotlin
inputSearchMen.setText(savedInstanceState?.getString(KEY_SEARCH_TEXT, ""))
```
Esto funcionaba PERO era frágil. Se cambió a:
```kotlin
if (savedInstanceState != null) {
    val savedText = savedInstanceState.getString(KEY_SEARCH_TEXT, "")
    inputSearchMen.setText(savedText)
}
```
**Ventaja:** Más explícito y seguro. El flujo es:
1. setContentView() primero
2. Obtener referencias
3. Restaurar estado
4. Configurar listeners

---

## 📊 DECISIONES DE ARQUITECTURA

### ¿Por qué 3 Activities separadas?
```
MainActivity
    ↓
  ┌─────────────┐
  ↓             ↓
MenActivity  WomenActivity

Ventajas:
- Cada pantalla es independiente
- El estado se gestiona por Activity
- Fácil de mantener y expandir
- Cada una tiene su onSaveInstanceState()

Desventajas:
- Más código repetido (Men y Women son similares)
- Pero para esta etapa del proyecto está bien
```

### ¿Por qué usar onSaveInstanceState()?
- Android destruye y recrea Activities al rotar
- onSaveInstanceState() permite guardar datos temporales
- No es para datos persistentes (para eso usarías Room o SharedPreferences)
- Es automático y simple

---

## 🔄 FLUJOS PRINCIPALES

### Flujo 1: Navegar de Menú a Catálogo
```
1. Usuario abre app → MainActivity onCreate()
2. Ve 2 botones (MEN, WOMEN)
3. Toca MEN → Intent("MenActivity") → startActivity()
4. MenActivity onCreate() → muestra búsqueda
5. Usuario escribe "remeras" en el buscador
6. Aparece inputSearchMen con el texto
```

### Flujo 2: Rotar pantalla (Estado sobrevive)
```
1. Usuario escribe "pantalones" en MenActivity
2. Rota la pantalla (landscape/portrait)
3. onSaveInstanceState() se llama automáticamente
4. Guarda: Bundle { "key_search_text_men" → "pantalones" }
5. Activity se destruye y recrea
6. onCreate() con savedInstanceState
7. Restaura el texto → inputSearchMen muestra "pantalones" ✅
```

### Flujo 3: Volver al Menú
```
1. Usuario está en MenActivity
2. Toca botón "atrás" (btnBack)
3. btnBack.setOnClickListener { finish() }
4. finish() → MenActivity se destruye
5. Vuelve a MainActivity (la anterior)
```

---

## 🐛 TESTING: Verificar que el estado se preserva

### Cómo probar:
1. Ejecuta la app
2. Toca MEN
3. Escribe "test" en el buscador
4. Rota el dispositivo (Ctrl+F12 en emulador o girar físico)
5. **Esperado:** El texto "test" sigue ahí ✅
6. **Si no:** Hay error en onSaveInstanceState()

---

## 📝 CHECKLIST PARA LA PRESENTACIÓN

- [ ] Explicar el problema: "Necesitábamos un catálogo donde usuarios busquen productos"
- [ ] Estructura: "3 Activities → MainActivity (menú), MenActivity (búsqueda hombres), WomenActivity (búsqueda mujeres)"
- [ ] Estado: "onSaveInstanceState() preserva la búsqueda al rotar"
- [ ] Demo: Escribir algo, rotar pantalla, verificar que el texto permanece
- [ ] Explicar por qué: "Android destruye Activities al rotar, por eso necesitamos guardar el estado"

---

## 🚀 PRÓXIMOS PASOS (Para mejorar)

1. **Agregar la interfaz de mujeres:** Ya existe activity_women.xml (solo falta llenar con contenido)
2. **Agregar persistencia:** Si quieres guardar búsquedas después de cerrar la app:
   - Usa Room (base de datos local)
   - O SharedPreferences (datos simples)
3. **Agregar más pantallas:** Detalle de producto, carrito, etc.
4. **Mejorar UI:** Agregar imágenes, animaciones, etc.

---

## 💡 RESPUESTAS PARA LA PRESENTACIÓN

**P: ¿Por qué se perdía el texto antes?**
R: Porque usábamos solo `?.let` sin verificar explícitamente el savedInstanceState. Ahora usamos `if (savedInstanceState != null)` que es más seguro y legible.

**P: ¿Qué es onSaveInstanceState()?**
R: Un método que Android llama automáticamente cuando va a destruir una Activity (como al rotar). Guardamos datos en un Bundle que luego podemos recuperar en onCreate().

**P: ¿Por qué 3 Activities?**
R: Separación de responsabilidades. Cada pantalla tiene su propia lógica y estado. Es más fácil de mantener que tener todo en una sola Activity.

**P: ¿Qué pasa si cierro y abro la app de nuevo?**
R: Se pierde el texto de búsqueda (porque onSaveInstanceState es temporal). Si queremos persistencia, necesitamos Room o SharedPreferences.


