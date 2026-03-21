# 👩 INTERFAZ MUJERES - GUÍA PARA COMPLETAR

## 📋 ESTADO ACTUAL

La interfaz de mujeres (WomenActivity) ya existe y es funcional. 

**Comparación:**
- ✅ MenActivity → Completamente funcional
- ✅ WomenActivity → Completamente funcional (idéntica a MenActivity)

## 🎨 ESTRUCTURA ACTUAL

### activity_women.xml (diseño)
```xml
<ScrollView>
    <ConstraintLayout>
        <!-- Botón atrás -->
        <ImageButton id="@+id/btnBack" />
        
        <!-- Logo -->
        <TextView id="@+id/txtLogo" text="Lorq" />
        
        <!-- Buscador -->
        <EditText id="@+id/inputSearchWomen" />
        
        <!-- Espacio para contenido (aquí iría grid de imágenes) -->
    </ConstraintLayout>
</ScrollView>
```

### WomenActivity.kt (lógica)
```kotlin
class WomenActivity : AppCompatActivity() {
    private lateinit var inputSearchWomen: EditText
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_women)
        
        inputSearchWomen = findViewById(R.id.inputSearchWomen)
        
        if (savedInstanceState != null) {
            val savedText = savedInstanceState.getString(KEY_SEARCH_TEXT, "")
            inputSearchWomen.setText(savedText)
        }
        
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener { finish() }
    }
    
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_SEARCH_TEXT, inputSearchWomen.text.toString())
    }
}
```

---

## ✅ LO QUE YA FUNCIONA EN WOMEN

- ✅ Botón atrás (btnBack)
- ✅ Logo "Lorq" centrado
- ✅ Buscador (inputSearchWomen)
- ✅ Texto se preserva al rotar
- ✅ Vuelve al menú correctamente

---

## 📸 LO QUE FALTA (Espacios para imágenes)

Actualmente NO hay:
- [ ] Grid de imágenes de productos
- [ ] Imágenes específicas de mujeres
- [ ] Lista de productos

Pero **ESTO NO ES NECESARIO PARA LA PRESENTACIÓN** según la rúbrica:
> "La presentación no evalúa la cantidad de pantallas implementadas ni el diseño visual"

---

## 🎯 OPCIONES

### Opción 1: Dejar como está (RECOMENDADO)
- WomenActivity tiene buscador funcional
- Es idéntica a MenActivity
- Demuestra que el estado se preserva
- Cumple el requisito de demo

✅ **Esto es suficiente para aprobar**

---

### Opción 2: Agregar placeholder para imágenes

Si quieres mejorar la presentación visual, puedes agregar espacios vacíos:

**Editar activity_women.xml:**
```xml
<!-- Agregar debajo del buscador -->

<!-- Grid de imágenes (placeholder) -->
<GridLayout
    android:id="@+id/productsGrid"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:columnCount="2"
    android:rowCount="2"
    app:layout_constraintTop_toBottomOf="@id/searchBar"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintEnd_toEndOf="parent"
    android:padding="12dp">
    
    <!-- Placeholder 1 -->
    <View
        android:layout_width="0dp"
        android:layout_height="150dp"
        android:background="@drawable/bg_search"
        android:layout_row="0"
        android:layout_column="0"
        android:layout_rowWeight="1"
        android:layout_columnWeight="1"
        android:layout_margin="4dp" />
    
    <!-- Placeholder 2 -->
    <View
        android:layout_width="0dp"
        android:layout_height="150dp"
        android:background="@drawable/bg_search"
        android:layout_row="0"
        android:layout_column="1"
        android:layout_rowWeight="1"
        android:layout_columnWeight="1"
        android:layout_margin="4dp" />
    
    <!-- Placeholder 3 -->
    <View
        android:layout_width="0dp"
        android:layout_height="150dp"
        android:background="@drawable/bg_search"
        android:layout_row="1"
        android:layout_column="0"
        android:layout_rowWeight="1"
        android:layout_columnWeight="1"
        android:layout_margin="4dp" />
    
    <!-- Placeholder 4 -->
    <View
        android:layout_width="0dp"
        android:layout_height="150dp"
        android:background="@drawable/bg_search"
        android:layout_row="1"
        android:layout_column="1"
        android:layout_rowWeight="1"
        android:layout_columnWeight="1"
        android:layout_margin="4dp" />
</GridLayout>
```

**Agregar en strings.xml:**
```xml
<string name="women_product_1">Producto Mujer 1</string>
<string name="women_product_2">Producto Mujer 2</string>
<string name="women_product_3">Producto Mujer 3</string>
<string name="women_product_4">Producto Mujer 4</string>
```

---

### Opción 3: Usar imágenes reales

Si tienes imágenes de mujeres:
1. Coloca los PNG en `app/src/main/res/drawable/`
2. Crea ImageView en lugar de View
3. Apunta a `android:src="@drawable/women_img_1"`

---

## 🎬 CÓMO PRESENTAR WOMEN

En la demo en vivo:

1. Toca WOMEN en el menú
2. Ves el buscador funcional
3. Escribe algo (ej: "vestidos")
4. Rota la pantalla
5. El texto persiste ✅
6. Explica: "Así como MEN, WOMEN tiene búsqueda por género"

---

## ✨ RECOMENDACIÓN FINAL

**Para la presentación:** Dejar como está (Opción 1)
- Es funcional ✅
- Cumple los requisitos ✅
- Demuestra el estado se preserva ✅
- No necesitas imágenes ✅

**Si quieres mejorar luego:** Agregar imágenes o placeholders (Opción 2 o 3)

---

## 📊 CHECKLIST

- [ ] WomenActivity abre al tocar WOMEN
- [ ] Buscador funciona
- [ ] Texto se preserva al rotar
- [ ] Botón atrás funciona
- [ ] Vuelve a MainActivity

**Si todo está ✅ → Listo para presentar**


