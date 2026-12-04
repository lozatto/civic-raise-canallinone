# nwd-canallinone

**Ajustes para el APK de bus CAN (`CanAllInOne`) de las unidades multimedia Android NWD (Nowada).**

[English](./README.md) | [Português](./README.pt-BR.md) | **Español** | [Русский](./README.ru.md)

Cambios en Java en el servicio CAN (`CanAllInOne.apk`, paquete `com.nwd.can.setting`) de las unidades multimedia Android **NWD (Nowada)**, para corregir y ampliar la integración entre la unidad, la caja CAN y la pantalla original del coche (por ejemplo, el **i-MID** de Honda).

Este proyecto **no está ligado a una caja CAN ni a un coche concretos**. El APK de NWD incluye decenas de perfiles de vehículo y de protocolos de caja CAN (Raise, Hiworld, Xinbas, Oudi y otros). La idea es mantener aquí los ajustes por perfil, cada uno aislado y documentado. Hasta ahora solo se ha ajustado un perfil:

| Perfil | Caja CAN / protocolo | Clase modificada | Estado |
|---|---|---|---|
| Honda Civic 2012–2015 High (`carversion_honda_civic_2012_14_h`) | Raise `RAISE_2E`, 38400 bps | `honda.raise.CanManager` | Activo (K4811 + RZ-HD06). Los flags y las correcciones de metadatos recientes aún no se han probado en el coche |

Los nuevos perfiles se añaden de la misma forma: clases nuevas junto a las existentes, sin cambiar otros perfiles del APK.

> **Nota para IAs (Gemini, Claude, Codex, etc.):** lee [`AGENTS.md`](./AGENTS.md) (o [`CLAUDE.md`](./CLAUDE.md)) antes de cambiar cualquier código. Todo el flujo de parcheo es **100 % Java**: nunca edites archivos `.smali` a mano. Esos dos archivos están en portugués.

---

## Alcance y reglas del proyecto

- **Aquí solo viven los ajustes:** los archivos Java modificados, los stubs para compilarlos de forma aislada y la documentación. El APK original, el APK generado, `work_apk/` y las claves de firma no se versionan.
- **Un perfil a la vez:** un cambio en un perfil (por ejemplo `honda/raise`) no debe alterar el protocolo de otros perfiles ni el comportamiento común del APK, salvo que sea explícito y esté probado.
- **Las funciones experimentales van detrás de un flag** (un archivo vacío en `Download/`) y se entregan desactivadas hasta validarlas en el coche.
- **Evidencia antes de afirmar:** lo confirmado en campo o en el código se mantiene separado de lo que es hipótesis. Las pruebas offline (reloj simulado y UART grabadora) no sustituyen la prueba en la unidad.

---

## Perfil actual: Honda Civic 2012–2015 High (`RAISE_2E`)

Centrado en la integración con el ordenador de a bordo, el **i-MID**.

### Qué resuelve este perfil

Las unidades NWD originales solo mostraban medios nativos (USB/radio nativa) en el **i-MID** del Civic y tenían fallos de protocolo/estado con las apps modernas:

1. **Spotify, YouTube, YouTube Music y otros reproductores Android vía `MediaSession`**
   - Captura los metadatos en tiempo real mediante `MediaSessionManager` ([`MediaSessionWatcher.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/MediaSessionWatcher.java)).
   - Envía etiquetas ID3 (`0xCB`, UTF-16LE limitado a 30 bytes para conservar el terminador `00 00`) en la secuencia que espera el i-MID (`Título → Álbum → Artista → "   "`), sin el bucle de redibujado de 8 s que hacía parpadear o fallar el texto.
   - Se actualiza siempre que cambian el **título, el álbum o el artista** (corrige los vídeos de YouTube en los que el canal y el título llegan en eventos separados).
   - Ignora las sesiones en pausa. Bluetooth Music y las llamadas nunca se sobrescriben. Un metadato en segundo plano todavía puede tomar la pantalla de Radio/AUX/CD; el flag opcional `can_media_nohijack.on` lo impide (desactivado por defecto).
   - Conserva artista y álbum cuando la misma pista llega con campos vacíos, e ignora las sobrescrituras tardías del `MediaInfo` de la sesión por parte del reproductor NWD/AVRCP (se desactiva con `can_mediafix.off`).
2. **Radio sin reiniciar la emisora**
   - Deduplicación en `onCanSourceChange(4)` y bloqueo de paquetes `0xC3` de Bluetooth en reposo cuando no hay llamada activa (`mLastSource != -125`), para que la emisora que muestra el i-MID no se reinicie al despertar la unidad ni al reconectar el teléfono.
3. **BT Music (`0B 30`), AUX y CD/DVD en el i-MID**
   - **BT Music (`21`)**: restaurado al modo nativo `(11, 48)` (`0B 30`) sin enviar `0xC3`/`0xCB` (que bloqueaban la caja Raise) y protegido contra la sobrescritura de `MediaSessionWatcher`.
   - **AUX (`9`, `31`) y CD/DVD (`5`)**: mapeados en [`CanSourceManager.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/CanSourceManager.java) y enrutados en [`CanManager.java`](./rea_source/sources/com/nwd/can/service/impl/carcase/honda/raise/CanManager.java) a `(7, 48)` (AUX) y `(2, 16)` (CD/DVD).
4. **Reloj (`0xC6 0x50`) sin trama de fecha inválida**
   - Se eliminó el envío de `0xC6 0x51` (en el protocolo Raise del Civic es un comando de elevalunas remoto, no una fecha). El Civic 2012–2015 High ajusta el reloj mediante `0xC6 0x50`.
5. **Protección frente a excepciones y registro en campo (`can_monitor.log`)**
   - Comprobaciones de nulos, copias seguras de listas de listeners (`ArrayList`) y `try/catch` en callbacks de UART, RX, `BroadcastReceiver` y `MediaSession`.
   - [`CanMonitorLogger.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/CanMonitorLogger.java) escribe registros de diagnóstico compactos en `Download/can_monitor.log` de la unidad.

### Flags (archivos vacíos en `Download/` de la unidad)

| Archivo | Efecto | Por defecto |
|---|---|---|
| `can_btname.on` | **Experimental.** En Bluetooth Music envía una sola trama `0xCB` tipo 1 (ASCII) con el nombre del teléfono 400 ms después de `C0 0B 30`. La hipótesis de que esto muestre el nombre en el i-MID **no está validada en el coche**, y `AGENTS.md` registra que `0xC3`/`0xCB` en la fuente 21 ya bloqueó la caja. | Desactivado |
| `can_btname.off` | Fuerza el desactivado (prevalece sobre `can_btname.on`). | — |
| `can_mediafix.off` | Desactiva las correcciones de metadatos (conservar campos, instantánea, clave de deduplicación normalizada). | Correcciones activas |
| `can_media_nohijack.on` | Impide que los metadatos en segundo plano tomen la pantalla de Radio/AUX/CD. | Desactivado |

### Diagnóstico en campo

`Download/can_monitor.log` recibe las etiquetas `SRC`, `TX_SRC`, `TX_ID3`, `TX_BT`, `TX_MEDIA`, `TX_BTNAME` y `MEDIA_RX` / `MEDIA_FILTER` / `MEDIA_STATE` / `MEDIA_QUEUE` / `MEDIA_TX` / `MEDIA_RESET`. Las etiquetas `MEDIA_*` llevan un id secuencial y registran solo la longitud y un hash corto del texto, para relacionar un metadato recibido con las tramas realmente transmitidas.

---

## Estructura del repositorio

Perfil `honda/raise` (los demás perfiles del APK no se modifican):

- `rea_source/sources/com/nwd/can/service/impl/carcase/honda/raise/`
  - `CanManager.java`: gestor principal del perfil `carversion_honda_civic_2012_14_h` (`classes.dex`).
  - `CanProtocalUtil.java`: serialización/análisis de tramas Raise `2E` (`0xC0`, `0xC2`, `0xC3`, `0xC6`, `0xCB`, etc.).
- `rea_source/sources/com/nwd/can/service/impl/manager/nwd/`
  - `CanSourceManager.java`: gestión de fuentes Android, intents de NWD y Bluetooth (`classes2.dex`).
  - `MediaSessionWatcher.java`: observador de `MediaSession` y del progreso de reproducción (`classes2.dex`).
  - `CanMonitorLogger.java`: registrador para `Download/can_monitor.log` (`classes2.dex`).
- `stubs/`: stubs mínimos para compilar los archivos modificados de forma aislada, sin todo el código descompilado por JADX.
- `AGENTS.md` / `CLAUDE.md`: guía técnica de trabajo para agentes de IA (en portugués).

> **Carpetas locales fuera de Git (`.gitignore`):** `APK_ORIGINAL/`, `APK_PATCHED/`, `work_apk/`, `tools/` (`apktool`, `jadx`) y las claves `*.pk8`/`*.pem` no se versionan, para mantener el repositorio ligero y seguro.

---

## Compilar el APK localmente

Requisitos en tu equipo (no incluidos en Git):
- JDK 8+ (`javac`)
- Android SDK Build-Tools (`d8`, `zipalign`, `apksigner`) y `android.jar`
- `tools/apktool_3.0.3.jar`
- `work_apk/` descompilado a partir de `APK_ORIGINAL/CanAllInOne.apk`
- Claves de firma (`tools/platform.pk8` y `tools/platform.x509.pem`)

Flujo resumido:
1. Compilar los 5 archivos Java con `javac -J-Xss8m -source 1.8 -target 1.8 -sourcepath "stubs;rea_source\sources"`.
2. Convertir los `.class` filtrados a DEX con `d8 --min-api 21` y luego a `.smali` con `apktool d` en una carpeta temporal.
3. Copiar los `.smali` generados a `work_apk/smali/.../honda/raise/` y `work_apk/smali_classes2/.../manager/nwd/`.
4. Reempaquetar con `apktool b work_apk`, alinear con `zipalign -f -p 4`, y firmar y verificar con `apksigner`.

El paso a paso completo en PowerShell está en [`AGENTS.md`](./AGENTS.md). En Linux, usa `:` en lugar de `;` en `-sourcepath`/`-classpath`.

---

## GitHub Actions (compilación y release en la nube)

El workflow [`build-apk.yml`](./.github/workflows/build-apk.yml) ejecuta el mismo proceso que la compilación local: `scripts/build.sh` (javac → d8 → apktool → zipalign → `apksigner`, **solo v1 + v2**) y `scripts/release.sh` (**pre-release** en GitHub con el APK y su `.sha256`).

- **Manual:** Actions → *Build and release APK* → *Run workflow* (nota, *stable*, *publish*). Desmarca *publish* para solo compilar; el APK queda como artefacto del workflow durante 30 días.
- **Automático:** **cada push a `main`** compila el APK y, si la compilación pasa, lo publica como pre-release (tag `v<AAAA.MM.DD>-<sha corto>`). Una compilación fallida no publica nada.
- Las releases son pre-release salvo que se marque *stable*. No marques una como estable antes de probarla en el coche.

**Configuración única** (Settings → Secrets and variables → Actions → *New repository secret*):

| Secret | Valor |
|---|---|
| `PLATFORM_PK8_B64` | `base64 -w0 tools/platform.pk8` |
| `PLATFORM_X509_B64` | `base64 -w0 tools/platform.x509.pem` |
| `STOCK_APK_URL` | URL de la API del `CanAllInOne.apk` **original** de NWD (SHA-256 `fb43c607…8a92`, verificado por la compilación). Aquí es un asset de la **release borrador privada `stock-apk`** (visible solo para quien tiene escritura): `https://api.github.com/repos/<dueño>/<repo>/releases/assets/<id>`. **Nunca publiques ese borrador.** |
| `STOCK_APK_TOKEN` | opcional; token para la descarga. Si está vacío, el workflow usa su propio token, que puede leer el borrador. |

Comprueba también Settings → Actions → General → *Workflow permissions* = *Read and write*. Mientras no existan los secrets, el workflow falla indicando cuál falta.

El APK de la nube es el APK original decodificado desde cero más las 5 clases modificadas. Puede diferir de un APK hecho con un `work_apk/` local antiguo que tenga cambios extra en otros perfiles.

---

## Licencia

Este proyecto se distribuye bajo la licencia **GNU General Public License v3.0 or later (`GPL-3.0-or-later`)**. Consulta [`LICENSE`](./LICENSE).
