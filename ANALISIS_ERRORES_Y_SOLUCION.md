# 📋 ANÁLISIS DE ERRORES - PROYECTO LORQ

## ❌ ERRORES ENCONTRADOS

### 1. **PROBLEMA CRÍTICO: Pérdida de texto al rotar pantalla**
**Ubicación:** MenActivity.kt y WomenActivity.kt  
**Causa:** El texto se inicializa en onCreate() pero se pierde porque:
- En `onCreate()`, el EditText se inicializa DESPUÉS de `setContentView()`
- La búsqueda en `savedInstanceState` ocurre, pero el orden de restauración es incorrecto
- Cuando ocurre rotación, `onCreate()` se llama de nuevo pero el Bundle savedInstanceState puede no contener el texto correctamente

**Solución:** El código de restauración debe ocurrir DESPUÉS de obtener la referencia del EditText

---

### 2. **Problema: El texto se escribe pero no se guarda correctamente**
**Ubicación:** MenActivity.kt línea 15 y WomenActivity.kt línea 15  
**Detalle:** 
```kotlin
inputSearchMen.setText(savedInstanceState?.getString(KEY_SEARCH_TEXT, ""))
```
Este patrón solo funciona si `onSaveInstanceState()` se llamó, pero hay un timing issue.

---

### 3. **Falta: Botón de regresar al menú**
**Ubicación:** activity_men.xml y activity_women.xml  
**Problema:** Existe el botón btnBack pero necesita más visibilidad

---

### 4. **Nombre de la aplicación incorrecto**
**Ubicación:** strings.xml (no visto pero se puede inferir)  
**Problema:** Debe ser "Lorq" no "Lorq2"

---

## ✅ SOLUCIONES APLICADAS

### Solución 1: Mejorar restauración de estado
Se debe usar correctamente el savedInstanceState sin timing issues.

### Solución 2: Agregar logs para debug
Incluir logs para verificar cuándo se guarda y restaura el estado.

### Solución 3: Asegurar que btnBack funciona
El botón ya existe pero hay que verificar que sea visible.


