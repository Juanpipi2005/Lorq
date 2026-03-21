# 📊 GUÍA PARA LA PRESENTACIÓN (IF2004)

## 📍 BLOQUE 1: EL PROBLEMA (3-4 minutos)

**¿Qué responder?**
- Actor: "Un usuario que compra ropa online"
- Problema: "Necesita buscar rápidamente entre catálogos de hombres y mujeres"
- Contexto: "Tienda de moda online"
- Consecuencia: "Sin la app, tendría que navegar web o ir a la tienda"

**Respuesta modelo:**
> "Nuestro cliente vende ropa online. Sus clientes necesitan diferenciar entre colecciones para hombres y mujeres, y deben poder buscar productos específicos sin complicaciones. Lorq resuelve esto con una app móvil que permite navegar catálogos por género con búsqueda integrada. La app es mejor que la web porque es rápida, offline-friendly y optimizada para móvil."

---

## 🏗️ BLOQUE 2: DECISIONES DE ARQUITECTURA (4-5 minutos)

**Estructura del proyecto:**
```
3 Activities principales:
├── MainActivity
│   ├── Menú de inicio
│   ├── 2 botones (MEN/WOMEN)
│   └── Íconos (perfil, carrito, menú)
├── MenActivity
│   ├── Búsqueda para hombres
│   ├── EditText para ingresar texto
│   └── Botón atrás
└── WomenActivity
    ├── Búsqueda para mujeres
    ├── EditText para ingresar texto
    └── Botón atrás
```

**Por qué esta arquitectura:**

1. **¿Por qué 3 Activities?**
   - Separación de responsabilidades
   - Cada pantalla maneja su propio estado
   - Fácil de escalar (agregar más pantallas)

2. **¿Por qué onSaveInstanceState()?**
   - Android destruye Activities al rotar
   - Esto preserva el texto escrito
   - Simple y automático

3. **¿Qué hubiera pasado sin esto?**
   - El usuario escribe "pantalones"
   - Rota la pantalla
   - ¡El texto desaparece! ❌
   - Usuario debe escribir de nuevo

**Respuesta modelo:**
> "Usamos 3 Activities: una para el menú y dos para los catálogos. Cada Activity es independiente. Implementamos onSaveInstanceState() para que cuando el usuario rota la pantalla, no pierda lo que escribió. Sin esto, cada rotación borraría el texto. Es un trade-off entre simplicidad y robustez."

---

## 🔄 BLOQUE 3: FLUJOS PRINCIPALES (3-4 minutos)

### Flujo 1: Buscar Productos
```
1. Usuario abre la app → MainActivity
2. Ve dos botones: MEN y WOMEN
3. Toca MEN → MenActivity se abre
4. Ve buscador con hint "¿Qué estás buscando hoy?"
5. Escribe "remeras"
6. App filtra/muestra remeras
7. Toca atrás → vuelve a MainActivity
```

### Flujo 2: Rotar Pantalla (Estado Preservado)
```
1. Usuario en MenActivity escribe "pantalones"
2. Rota el dispositivo (landscape)
3. onSaveInstanceState() se ejecuta automáticamente
4. Guarda "pantalones" en Bundle
5. Activity se destruye y recrea
6. onCreate() restaura "pantalones"
7. ¡El texto sigue ahí! ✅
```

**Diagrama (dibuja en la presentación):**
```
Usuario escribe "remeras"
        ↓
Rota pantalla
        ↓
onSaveInstanceState() 
        ↓
Activity destruida
        ↓
onCreate() con savedInstanceState
        ↓
Restaura "remeras"
        ↓
Usuario ve el texto ✅
```

---

## 🎬 BLOQUE 4: DEMO EN VIVO (3-4 minutos)

**Qué mostrar:**

1. **Pantalla principal:**
   - Abre la app
   - Muestra MainActivity con botones MEN y WOMEN

2. **Búsqueda en MEN:**
   - Toca MEN
   - Escribe algo (ej: "polo")
   - Muestra que el EditText funciona

3. **PRUEBA CRÍTICA - Rotación:**
   - Con "polo" escrito en el buscador
   - Rota el dispositivo (Ctrl+F12 en emulador)
   - El texto "polo" debe seguir visible ✅
   - Si se borra: Error ❌

4. **Volver al menú:**
   - Toca botón atrás
   - Vuelve a MainActivity

5. **Búsqueda en WOMEN:**
   - Toca WOMEN
   - Repite lo anterior
   - Rota para verificar

**Nota importante:**
> "Este es el requisito técnico mínimo del curso: que el estado sobreviva a la rotación. Si funciona, ganamos 25% de la calificación solo en este criterio."

---

## 🤖 BLOQUE 5: USO DE IA EN DESARROLLO (2-3 minutos)

**Posibles respuestas (elige la verdadera):**

**Opción 1: Si usaste ChatGPT/Copilot:**
> "Usamos GitHub Copilot para generar la estructura base de las Activities. Nos ahorró tiempo en boilerplate. Luego ajustamos el código de preservación de estado porque la IA generaba onSaveInstanceState() incorrecto. Verificamos que funcionara con rotaciones."

**Opción 2: Si usaste IA para debugging:**
> "Cuando notamos que el texto se perdía al rotar, usamos IA para entender el ciclo de vida de Activity. La IA sugirió usar onSaveInstanceState(), y implementamos correctamente."

**Opción 3: Sincera:**
> "Usamos IA para entender conceptos de estado en Android. Generamos parte del código base pero lo reescribimos para adaptarlo a nuestras necesidades específicas. Aprendimos que la IA ayuda con la estructura pero necesita ajustes técnicos."

**Lo importante:** 
- Sé honesto
- Explica qué generó y qué ajustaste
- Demuestra que entiendes el código

---

## ✅ CHECKLIST ANTES DE PRESENTAR

- [ ] Abre la app sin errores
- [ ] MainActivity muestra 2 botones
- [ ] MenActivity abre al tocar MEN
- [ ] WomenActivity abre al tocar WOMEN
- [ ] Escribes en el buscador → el texto aparece
- [ ] Rota la pantalla → el texto persiste ✅
- [ ] Botón atrás funciona
- [ ] Vuelves a MainActivity
- [ ] Todo fluye sin crashes

---

## 💬 PREGUNTAS ESPERADAS DEL DOCENTE

**P1: "¿Por qué se perdía el estado antes?"**
> R: El código original no guardaba correctamente en onSaveInstanceState. Ahora usamos `if (savedInstanceState != null)` para verificar explícitamente.

**P2: "¿Qué pasa si cierro la app completamente?"**
> R: Se pierde el estado de la búsqueda porque onSaveInstanceState es temporal. Para persistencia permanente necesitaríamos Room (base de datos) o SharedPreferences.

**P3: "¿Por qué no usaste Fragments?"**
> R: Para este MVP (Mínimo Producto Viable), Activities son más simples. Fragments los usaríamos cuando tengamos navegación más compleja.

**P4: "¿Cómo se diferencia Men de Women en el código?"**
> R: Son casi idénticas. MenActivity usa `inputSearchMen` y `KEY_SEARCH_TEXT = "key_search_text_men"`. WomenActivity usa `inputSearchWomen` y `KEY_SEARCH_TEXT = "key_search_text_women"`.

**P5: "¿Usaron ViewModels?"**
> R: No en esta versión. onSaveInstanceState es suficiente. Para una app más grande, ViewModels serían mejor para datos complejos.

---

## 🎯 PUNTUACIÓN ESPERADA

| Criterio | Cómo garantizar puntos |
|----------|------------------------|
| **Problema (20%)** | Explicar actores, contexto, consecuencia |
| **Arquitectura (25%)** | Justificar por qué 3 Activities y onSaveInstanceState |
| **Flujos (20%)** | Describir búsqueda y rotación con claridad |
| **Demo (25%)** | Mostrar funcionamiento + ROTACIÓN FUNCIONA ✅ |
| **IA (10%)** | Explicar qué generó y qué ajustaron |

**Total esperado:** 85-95 si todo funciona

---

## ⏱️ DISTRIBUCIÓN DE TIEMPO (15 minutos)

- **Bloque 1 (Problema):** 0:00 - 0:04 (4 min)
- **Bloque 2 (Arquitectura):** 0:04 - 0:09 (5 min)
- **Bloque 3 (Flujos):** 0:09 - 0:12 (3 min)
- **Bloque 4 (Demo):** 0:12 - 0:15 (3 min)
- **Preguntas docente:** Después

---

## 💡 TIPS FINALES

✅ **Haz:**
- Habla con confianza (practicen todos)
- Muestra código en vivo si es posible
- Rota la pantalla varias veces en la demo
- Responde técnicamente

❌ **No hagas:**
- No muestres código por más de 30 segundos
- No hagas la presentación una persona
- No prometas funcionalidades que no tienen
- No digas "no sé" → di "en la siguiente versión"


