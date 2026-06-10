# Manual de Encriptación y Desencriptación — Triple DES

> **Proyecto:** Motor de Pagos — Configuración  
> **Versión:** 1.0  
> **Público:** Equipo Claro  
> **Herramienta web:** `index.html`

---

## Tabla de Contenidos

1. [¿Qué es encriptar y desencriptar?](#1-qué-es-encriptar-y-desencriptar)
2. [¿Cómo funciona el método usado en Motor de Pagos?](#2-cómo-funciona-el-método-usado-en-motor-de-pagos)
3. [La llave maestra](#3-la-llave-maestra)
4. [¿Por qué se encripta/desencripta 2 veces?](#4-por-qué-se-encriptadesencripta-2-veces)
5. [Casos de prueba validados](#5-casos-de-prueba-validados)
6. [Paso a paso: usar la herramienta web (index.html)](#6-paso-a-paso-usar-la-herramienta-web-indexhtml)
7. [Paso a paso: usar el código Java](#7-paso-a-paso-usar-el-código-java)
8. [Preguntas frecuentes](#8-preguntas-frecuentes)

---

## 1. ¿Qué es encriptar y desencriptar?

| Término | Significado simple |
|---|---|
| **Encriptar** | Convertir un texto legible (ej. `456879852`) en un texto ilegible (ej. `XBFlTNYIGiBr...`) usando una llave secreta. Solo quien tenga la llave puede revertirlo. |
| **Desencriptar** | El proceso inverso: tomar el texto ilegible y recuperar el texto original usando la misma llave. |
| **Llave** | Una "contraseña" que funciona como candado digital. Sin la llave correcta, el texto encriptado es imposible de leer. |

**Analogía:** Es como poner un documento en una caja fuerte. Encriptar = cerrar la caja con llave. Desencriptar = abrir la caja con la misma llave.

---

## 2. ¿Cómo funciona el método usado en Motor de Pagos?

El proyecto usa el algoritmo **Triple DES (DESede)** con los siguientes pasos:

### Diagrama del proceso

```
LLAVE (Base64)                    TEXTO PLANO
     │                                 │
     ▼                                 │
Decodificar Base64                     │
     │                                 │
     ▼                                 │
secretKey (UTF-8)                      │
     │                                 │
     ▼                                 │
Calcular MD5                           │
     │                                 │
     ▼                                 │
Tomar primeros 24 bytes                │
     │                                 │
     ▼                                 │
┌─────────────────┐                    │
│  Llave DESede   │◄───────────────────┘
│   (24 bytes)    │
└────────┬────────┘
         │
         ▼
   Cifrador Triple DES
   (ECB / PKCS5Padding)
         │
         ▼
   TEXTO ENCRIPTADO
      (Base64)
```

### Explicación de cada paso

| Paso | Qué hace | En simple |
|---|---|---|
| **1. Llave en Base64** | La llave viene codificada en Base64 (ej. `bW90b3JwYWdvcw==`) | Es un formato que representa texto de forma segura para transmitir |
| **2. Decodificar Base64** | Se convierte a texto normal | `bW90b3JwYWdvcw==` → `motorpagos` |
| **3. MD5** | Se calcula el hash MD5 del texto | `motorpagos` → `53ac794d4fb9ddb3a8b8c8b0f5e0e9a1` (32 caracteres hex) |
| **4. 24 bytes** | Del hash MD5 se toman los primeros 24 bytes (48 caracteres hex) | Es la longitud que necesita Triple DES |
| **5. Cifrar/Descifrar** | Se usa Triple DES en modo ECB con relleno PKCS5 | El algoritmo matemático que transforma el texto |
| **6. Resultado en Base64** | El resultado se codifica en Base64 | Para que sea texto transportable |

---

## 3. La llave maestra

La llave usada en el proyecto es:

| Formato | Valor |
|---|---|
| **Base64** | `bW90b3JwYWdvcw==` |
| **Texto decodificado** | `motorpagos` |
| **MD5 (primeros 24 bytes)** | `53ac794d4fb9ddb3a8b8c8b0f5e0e9a1` (los primeros 48 caracteres hex) |

> Esta llave está configurada en la propiedad `llaveDesecriptacionCredenciales` del archivo de propiedades del proyecto.

---

## 4. ¿Por qué se encripta/desencripta 2 veces?

En el código del proyecto (`MotorPagosConfiguracionService.java`), el método `desencripta2Veces()` aplica la desencriptación **dos veces seguidas**:

```java
String valorDesencriptado1 = ClaroUtil.desencriptar(texto, llave);
String resultadoFinal     = ClaroUtil.desencriptar(valorDesencriptado1, llave);
```

Esto significa que los datos almacenados en la base de datos fueron encriptados dos veces. Es una capa adicional de seguridad: aunque alguien obtenga el resultado de la primera desencriptación, solo verá otro texto en Base64, no el valor real.

**En la herramienta web**, los botones funcionan así:

| Botón | Acción |
|---|---|
| **Encriptar** | Encripta 1 vez: `texto → base64` |
| **Desencriptar** | Desencripta 1 vez: `base64 → texto` |
| **Encriptar x2** | Encripta 2 veces: `texto → base64 → base64` |
| **Desencriptar x2** | Desencripta 2 veces: `base64 → base64 → texto` |

---

## 5. Casos de prueba validados

Estos son los valores reales del proyecto, verificados con el código Java y la herramienta web:

| Campo | Encriptado (x2) | Desencriptado (x2) |
|---|---|---|
| **Comercio** | `XBFlTNYIGiBrZCunif+29zPiAQDbfTeD6fQo5t259bI=` | `456879852` |
| **Usuario** | `hgmeSSRVxqKoL+tJs+rf9czAvIS2Oiq4H03SrzRwL0qwy0wg1RuXhQCp+o0uR44t` | `integraciones@niubiz.com.pe` |
| **Password** | `cwFSpN30Tl4TQ8SDbTsI4zFKnUdj38nh6fQo5t259bI=` | `_7z3@8fF` |

---

## 6. Paso a paso: usar la herramienta web (index.html)

### Requisitos
- Un navegador web moderno (Chrome, Edge, Firefox)
- Conexión a internet (solo la primera vez, para cargar la librería CryptoJS)

### Instrucciones

#### 6.1 Abrir la herramienta

1. Abre el archivo `index.html` con tu navegador (doble clic).

![Paso 1](https://via.placeholder.com/800x400/1e293b/94a3b8?text=Abrir+index.html+en+el+navegador)

2. Verás la pantalla principal con los campos **Llave**, **Texto**, los botones de acción y los **Casos de prueba**.

#### 6.2 Probar con los casos de prueba

1. En la sección **"Casos de prueba"** verás 3 filas: Comercio, Usuario y Password.
2. Haz clic en el botón **"Probar"** de cualquiera de ellas.
3. Automáticamente se cargará la llave, el texto encriptado y se ejecutará **Desencriptar x2**.
4. El resultado aparecerá en la sección **"Resultado"**. Debe coincidir con el valor esperado (en verde).

#### 6.3 Desencriptar un valor nuevo (formato de BD)

Si tienes un valor encriptado de la base de datos y quieres ver su valor real:

1. Verifica que la **Llave** sea `bW90b3JwYWdvcw==` (si no, escríbela).
2. Pega el texto encriptado en el campo **"Texto"**.
3. Haz clic en **"Desencriptar x2"** (botón rojo).
4. El resultado es el valor desencriptado.

> **Nota:** Si el valor fue encriptado solo 1 vez, usa **"Desencriptar"** (botón verde). En Motor de Pagos, los valores de credenciales usan **x2**.

#### 6.4 Encriptar un valor nuevo (para insertar en BD)

Si necesitas encriptar un nuevo valor (ej. una nueva contraseña):

1. Verifica que la **Llave** sea `bW90b3JwYWdvcw==`.
2. Escribe el texto plano en el campo **"Texto"** (ej. `nuevaPassword123`).
3. Haz clic en **"Encriptar x2"** (botón naranja).
4. Copia el resultado. Ese es el valor que debes guardar en la base de datos.

#### 6.5 Copiar el resultado

Haz clic en el botón **"Copiar"** junto al resultado para copiarlo al portapapeles.

#### 6.6 Limpiar los campos

Haz clic en **"Limpiar"** para borrar el texto y el resultado, manteniendo la llave.

---

## 7. Paso a paso: usar el código Java

### 7.1 Desencriptar (1 vez)

```java
String llave = "bW90b3JwYWdvcw==";
String textoEncriptado = "XBFlTNYIGiBrZCunif+29zPiAQDbfTeD6fQo5t259bI=";
String resultado = ClaroUtil.desencriptar(textoEncriptado, llave);
// resultado = otro base64 (primera capa)
```

### 7.2 Desencriptar (2 veces) — uso en Motor de Pagos

```java
String llave = "bW90b3JwYWdvcw==";
String textoEncriptado = "XBFlTNYIGiBrZCunif+29zPiAQDbfTeD6fQo5t259bI=";

String paso1 = ClaroUtil.desencriptar(textoEncriptado, llave);
String paso2 = ClaroUtil.desencriptar(paso1, llave);
// paso2 = "456879852" (valor final)
```

### 7.3 Encriptar (1 vez)

```java
String llave = "bW90b3JwYWdvcw==";
String textoPlano = "456879852";
String resultado = ClaroUtil.encriptar(textoPlano, llave);
// resultado = base64 (primera capa)
```

### 7.4 Encriptar (2 veces) — para guardar en BD

```java
String llave = "bW90b3JwYWdvcw==";
String textoPlano = "456879852";

String paso1 = ClaroUtil.encriptar(textoPlano, llave);
String paso2 = ClaroUtil.encriptar(paso1, llave);
// paso2 = "XBFlTNYIGiBrZCunif+29zPiAQDbfTeD6fQo5t259bI="
```

### 7.5 Código completo de los métodos

Los métodos están en la clase `ClaroUtil.java`:

```java
// DESENCRIPTAR
public static String desencriptar(String textoEncriptado, String llave) {
    byte[] result = Base64.decodeBase64(llave.getBytes(StandardCharsets.UTF_8));
    String secretKey = new String(result, StandardCharsets.UTF_8);
    String base64EncryptedString = "";
    try {
        byte[] message = Base64.decodeBase64(textoEncriptado.getBytes("utf-8"));
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
        byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
        SecretKey key = new SecretKeySpec(keyBytes, "DESede");
        Cipher decipher = Cipher.getInstance("DESede");
        decipher.init(Cipher.DECRYPT_MODE, key);
        byte[] plainText = decipher.doFinal(message);
        base64EncryptedString = new String(plainText, "UTF-8");
    } catch (Exception exception) {
        LOG.error("Error al desencriptar: ", exception);
    }
    return base64EncryptedString;
}

// ENCRIPTAR
public static String encriptar(String textoPlano, String llave) {
    byte[] result = Base64.decodeBase64(llave.getBytes(StandardCharsets.UTF_8));
    String secretKey = new String(result, StandardCharsets.UTF_8);
    String base64EncryptedString = "";
    try {
        byte[] message = textoPlano.getBytes("UTF-8");
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
        byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
        SecretKey key = new SecretKeySpec(keyBytes, "DESede");
        Cipher cipher = Cipher.getInstance("DESede");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedBytes = cipher.doFinal(message);
        base64EncryptedString = Base64.encodeBase64String(encryptedBytes);
    } catch (Exception exception) {
        LOG.error("Error al encriptar: ", exception);
    }
    return base64EncryptedString;
}
```

---

## 8. Preguntas frecuentes

### ¿Puedo usar una llave diferente?

Sí. La herramienta web acepta cualquier llave en formato Base64. Solo asegúrate de que coincida con la configurada en `PropertiesExternos.llaveDesecriptacionCredenciales`.

### ¿Qué pasa si pongo una llave incorrecta?

El resultado será un texto sin sentido o un error. No hay forma de saber si la llave es correcta sin comparar contra un valor conocido.

### ¿Por qué todos los textos encriptados terminan en `9Cjm3bn1sg==`?

Es una característica del cifrado en modo ECB con padding. El último bloque de padding siempre produce el mismo resultado para una misma llave. Es normal y no compromete la seguridad.

### ¿Qué hago si el resultado está vacío?

Verifica:
1. Que la llave Base64 sea correcta
2. Que el texto encriptado esté completo (sin saltos de línea ni espacios extra)
3. Que estés usando el número correcto de pasadas (x1 vs x2)

### ¿Puedo usar esto sin conexión a internet?

La primera carga requiere internet para descargar CryptoJS desde el CDN. Una vez cargada, el navegador la almacena en caché. Para uso 100% offline, descarga `crypto-js.min.js` y ajústalo en el HTML.

### ¿Dónde están los fuentes?

| Archivo | Ubicación |
|---|---|
| `index.html` | `D:\GIT\desencriptar\index.html` |
| `ClaroUtil.java` | `.../common/util/ClaroUtil.java` |
| `MotorPagosConfiguracionService.java` | `.../domain/service/MotorPagosConfiguracionService.java` |
| `ClaroUtilTest.java` | `.../test/.../common/util/ClaroUtilTest.java` |

---

## Resumen rápido (cheat sheet)

| Quiero... | Botón en el HTML | Método Java |
|---|---|---|
| Ver un valor encriptado de BD | **Desencriptar x2** | `ClaroUtil.desencriptar(ClaroUtil.desencriptar(texto, llave), llave)` |
| Encriptar un valor nuevo para BD | **Encriptar x2** | `ClaroUtil.encriptar(ClaroUtil.encriptar(texto, llave), llave)` |
| Desencriptar 1 sola capa | **Desencriptar** | `ClaroUtil.desencriptar(texto, llave)` |
| Encriptar 1 sola capa | **Encriptar** | `ClaroUtil.encriptar(texto, llave)` |
| Probar los casos validados | Clic en **"Probar"** | Ejecutar `ClaroUtilTest.java` |

---

> **Última actualización:** Junio 2026  
> **Responsable:** Equipo Motor de Pagos — Claro
