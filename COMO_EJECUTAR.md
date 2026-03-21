# ▶️ CÓMO EJECUTAR EL PROYECTO - GUÍA RÁPIDA

## 🔴 SI NO TE EJECUTA

Sigue estos pasos en orden:

### Paso 1: Verificar que tienes Java instalado
```powershell
java -version
```
Si no te muestra nada, instala JDK 11 o superior desde https://www.oracle.com/java/technologies/downloads/

### Paso 2: Abre el proyecto en Android Studio
- Abre Android Studio
- File → Open
- Navega a: `D:\OneDrive - IUE\Desktop\workspace\Lorq2`
- Haz clic en OK

### Paso 3: Espera a que sincronice
- Android Studio descargará dependencias (Gradle)
- Puede tardar 2-5 minutos la primera vez
- Verás: "Gradle sync finished"

### Paso 4: Selecciona un emulador o dispositivo
**Opción A: Usar emulador (más fácil)**
- Tools → Device Manager
- Click en "Create device"
- Selecciona "Pixel 6" 
- Click "Next" → "Finish"
- El emulador se descarga

**Opción B: Usar dispositivo físico**
- Conecta tu teléfono por USB
- Activa "Modo de desarrollador" (toca 7 veces Número de compilación)
- Activa "Depuración por USB"
- Android Studio lo detectará

### Paso 5: Ejecuta la app
- Presiona **Shift + F10** (o Run → Run 'app')
- Espera a que compile (2-3 minutos)
- La app abre en el emulador/dispositivo

---

## ✅ VERIFICA QUE FUNCIONA

1. **Pantalla inicial:** Ves 2 botones (MEN y WOMEN) ✅
2. **Toca MEN:** Abre pantalla de búsqueda ✅
3. **Escribe algo:** Ej: "test" ✅
4. **Rota pantalla:** Ctrl+F12 (emulador)
   - El texto debe seguir ahí ✅
5. **Toca atrás:** Vuelve al menú ✅
6. **Toca WOMEN:** Igual que MEN ✅

---

## 🐛 ERRORES COMUNES Y SOLUCIONES

### Error 1: "Failed to resolve dependency"
**Solución:**
```powershell
cd "D:\OneDrive - IUE\Desktop\workspace\Lorq2"
./gradlew clean
./gradlew build
```

### Error 2: "Activity not found"
**Causa:** AndroidManifest.xml no tiene la Activity  
**Solución:** Ve a AndroidManifest.xml y verifica que tenga:
```xml
<activity android:name=".MenActivity" />
<activity android:name=".WomenActivity" />
```

### Error 3: "R cannot be resolved"
**Causa:** Build no sincronizó correctamente  
**Solución:**
```powershell
./gradlew clean
# Reconstruir en Android Studio: Build → Rebuild Project
```

### Error 4: "No emulator available"
**Solución:** Crea uno en Tools → Device Manager

---

## ⚡ COMANDOS EN TERMINAL

```powershell
# Navega a la carpeta
cd "D:\OneDrive - IUE\Desktop\workspace\Lorq2"

# Limpiar
./gradlew clean

# Compilar
./gradlew build

# Ejecutar tests
./gradlew test

# Limpiar y compilar
./gradlew clean build
```

---

## 🎬 VIDEO DEMO (Lo que debes ver)

1. App abre → MainActivity con 2 botones
2. Toca MEN → MenActivity con buscador
3. Escribe "remeras" → texto aparece en EditText
4. Rota pantalla (Ctrl+F12)
5. El texto "remeras" sigue ahí ✅ (CRÍTICO)
6. Toca atrás → vuelve a MainActivity
7. Toca WOMEN → igual proceso

---

## 📱 EMULADOR: CONTROL RÁPIDO

| Acción | Tecla |
|--------|-------|
| Rotar pantalla | Ctrl + F12 |
| Home | Ctrl + Shift + H |
| Back | Esc |
| Volumen + | Ctrl + ; |
| Volumen - | Ctrl + : |

---

## 💡 SI TODO FALLA

1. Cierra Android Studio
2. Navega a la carpeta: `D:\OneDrive - IUE\Desktop\workspace\Lorq2\app`
3. Borra la carpeta `build`
4. Abre Android Studio de nuevo
5. File → Sync with Gradle Files
6. Ejecuta de nuevo

---

## ✨ LISTO

Si llegaste hasta aquí y todo funciona: 

**¡Congrats! Tu app está lista para la presentación.** 🎉


