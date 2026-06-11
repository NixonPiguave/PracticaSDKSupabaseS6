# PracticaSDKSupabase

Aplicación nativa Android desarrollada en **Kotlin** que consulta información de alumnos almacenada en **Supabase** mediante su SDK oficial, y muestra los registros en un **ListView** con diseño personalizado para cada elemento.

## Descripción

La aplicación se conecta a una base de datos Supabase y obtiene los registros de la tabla `alumnos`. La información se visualiza mediante un `ListView` y un `AlumnoAdapter` personalizado que hereda de `ArrayAdapter<Alumno>`. Cada elemento muestra la fotografía del alumno, nombres completos, correo electrónico y número telefónico.

### Características

- Consulta asíncrona a Supabase con el SDK oficial
- ListView con adaptador personalizado
- Carga de imágenes con Glide y transformación circular (`circleCrop`)
- Spinners para selección de semestre y materia
- Credenciales seguras mediante `local.properties` y Gradle `BuildConfig`

## Capturas de pantalla

![Captura de funcionamiento](screenshots/captura-funcionamiento.png)

## Requisitos

- Android Studio (versión reciente recomendada)
- JDK 11 o superior
- Android SDK configurado
- Cuenta y proyecto en [Supabase](https://supabase.com)
- Conexión a internet

## Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/NixonPiguave/PracticaSDKSupabaseS6.git
cd PracticaSDKSupabaseS6
```

### 2. Configurar credenciales de Supabase

Las credenciales **no** están en el código fuente. Debes crear el archivo `local.properties` en la raíz del proyecto.

Puedes usar `local.properties.example` como referencia:

```properties
sdk.dir=C\:\\Users\\TU_USUARIO\\AppData\\Local\\Android\\Sdk
SUPABASE_URL=https://xxxxxxxx.supabase.co
SUPABASE_KEY=xxxxxxxxxxxxxxxxxxxxxxxx
```

Reemplaza los valores con tu URL y clave de Supabase. Android Studio suele generar automáticamente la línea `sdk.dir` al abrir el proyecto.

> **Importante:** El archivo `local.properties` está incluido en `.gitignore` y no debe subirse a GitHub.

### 3. Abrir el proyecto en Android Studio

1. Abre Android Studio
2. Selecciona **Open** y elige la carpeta del proyecto
3. Espera a que Gradle sincronice las dependencias

### 4. Ejecutar la aplicación

1. Conecta un dispositivo físico o inicia un emulador Android
2. Selecciona el dispositivo en la barra superior
3. Presiona **Run** (▶)

La actividad principal es `maincontenedor`, que muestra el logo institucional, los spinners de semestre y materia, y el listado de alumnos.

## Estructura del proyecto

```
app/src/main/java/com/example/practicasdksupabase/
├── adapters/
│   └── AlumnoAdapter.kt
├── models/
│   ├── Alumno.kt
│   └── Materia.kt
├── services/
│   ├── SupabaseManager.kt
│   └── SupabaseErrorHandler.kt
└── maincontenedor.kt

app/src/main/res/layout/
├── activity_maincontenedor.xml
└── item_alumno.xml
```

## Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Kotlin | Lenguaje principal |
| Supabase SDK (Postgrest) | Consulta de datos |
| Glide | Carga de imágenes |
| ListView + ArrayAdapter | Visualización de alumnos |
| Spinner | Selección de semestre y materia |

## Modelo de datos

```kotlin
data class Alumno(
    val id: Int,
    val nombres: String,
    val correo: String,
    val telefono: String,
    val foto: String
)
```

## Seguridad

- Las credenciales de Supabase se almacenan en `local.properties`
- Gradle las inyecta en `BuildConfig` en tiempo de compilación
- `local.properties` y la carpeta `build/` están excluidos del control de versiones

## Autor

NixonPiguave
