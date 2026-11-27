# Honda Civic 2012–2015 (`RAISE_2E`) — NWD `CanAllInOne` Patch

Modificações em Java no serviço CAN (`CanAllInOne.apk`) para centrais multimídia Android **NWD** com interface **Raise (`RAISE_2E`, 38400 bps)** em **Honda Civic 2012–2015 High (`carversion_honda_civic_2012_14_h`)**, com foco na integração com o computador de bordo **i-MID**.

> **Nota para IAs (Gemini, Claude, Codex, etc.):** leia [`AGENTS.md`](./AGENTS.md) (ou [`CLAUDE.md`](./CLAUDE.md)) antes de alterar qualquer código. Todo o fluxo de patch é **100% em Java** — nunca edite arquivos `.smali` manualmente.

---

## O que este projeto resolve

As centrais NWD originais exibiam apenas mídia nativa (pendrive/rádio nativo) na tela **i-MID** do Civic e possuíam falhas de protocolo/estado ao usar apps modernos:

1. **Spotify, YouTube, YouTube Music e players Android via `MediaSession`**
   - Captura metadados em tempo real via `MediaSessionManager` ([`MediaSessionWatcher.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/MediaSessionWatcher.java)).
   - Envia tags ID3 (`0xCB`, UTF-16LE limitado a 30 bytes para preservar o terminador `00 00`) na sequência nativa esperada pelo i-MID (`Título → Álbum → Artista → "   "`), sem loop de redesenho de 8s que fazia o texto piscar ou falhar.
   - Atualiza sempre que **título, álbum ou artista** mudam (corrige vídeos do YouTube onde canal e título chegam em eventos separados).
   - Ignora sessões pausadas/em segundo plano para não roubar a tela de Rádio, AUX, CD ou Bluetooth.
2. **Rádio sem zerar estação**
   - Deduplicação em `onCanSourceChange(4)` e bloqueio de pacotes `0xC3` ociosos de Bluetooth quando não há chamada ativa (`mLastSource != -125`), evitando que a estação exibida na i-MID zere ao acordar a central ou reconectar o celular.
3. **BT Music (`0B 30`), AUX e CD/DVD na i-MID**
   - **BT Music (`21`)**: restaurado para o modo nativo `(11, 48)` (`0B 30`) sem enviar `0xC3`/`0xCB` (que travavam a caixinha Raise), e protegido contra sobrescrita pelo `MediaSessionWatcher`.
   - **AUX (`9`, `31`) e CD/DVD (`5`)**: mapeados em [`CanSourceManager.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/CanSourceManager.java) e roteados em [`CanManager.java`](./rea_source/sources/com/nwd/can/service/impl/carcase/honda/raise/CanManager.java) para `(7, 48)` (AUX) e `(2, 16)` (CD/DVD).
4. **Relógio (`0xC6 0x50`) sem quadro inválido de data**
   - Removido o envio de `0xC6 0x51` (que no protocolo Raise do Civic é comando de vidro remoto, não data). O Civic 2012–2015 High atualiza relógio via `0xC6 0x50`.
5. **Blindagem de exceções e log em campo (`can_monitor.log`)**
   - Guards contra `null`, cópia segura de listeners (`ArrayList`) e `try/catch` em callbacks UART, RX, `BroadcastReceiver`s e `MediaSession`.
   - [`CanMonitorLogger.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/CanMonitorLogger.java) grava logs diagnósticos enxutos em `Download/can_monitor.log` na multimídia.

---

## Estrutura do repositório

- `rea_source/sources/com/nwd/can/service/impl/carcase/honda/raise/`
  - `CanManager.java` — Gerenciador principal do perfil `carversion_honda_civic_2012_14_h` (`classes.dex`).
  - `CanProtocalUtil.java` — Serialização/parse de frames `2E` Raise (`0xC0`, `0xC2`, `0xC3`, `0xC6`, `0xCB`, etc.).
- `rea_source/sources/com/nwd/can/service/impl/manager/nwd/`
  - `CanSourceManager.java` — Gerenciamento de fontes Android, intents NWD e Bluetooth (`classes2.dex`).
  - `MediaSessionWatcher.java` — Observador de `MediaSession` e progresso de reprodução (`classes2.dex`).
  - `CanMonitorLogger.java` — Logger para `Download/can_monitor.log` (`classes2.dex`).
- `stubs/` — Stubs mínimos para compilar isoladamente os arquivos alterados sem depender de todo o código descompilado pelo JADX.
- `AGENTS.md` / `CLAUDE.md` — Guia técnico de trabalho para agentes de IA.

> **Pastas locais fora do Git (`.gitignore`):** `APK_ORIGINAL/`, `APK_PATCHED/`, `work_apk/`, `tools/` (`apktool`, `jadx`) e chaves `*.pk8`/`*.pem` não são versionadas para manter o repositório leve e seguro.

---

## Como compilar e gerar o APK localmente

Pré-requisitos no ambiente local (não incluídos no Git):
- JDK 8+ (`javac`)
- Android SDK Build-Tools (`d8`, `zipalign`, `apksigner`) e `android.jar`
- `tools/apktool_3.0.3.jar`
- `work_apk/` descompilado a partir de `APK_ORIGINAL/CanAllInOne.apk`
- Chaves de assinatura (`tools/platform.pk8` e `tools/platform.x509.pem`)

Fluxo resumido:
1. Compilar os 5 arquivos Java com `javac -J-Xss8m -source 1.8 -target 1.8 -sourcepath "stubs;rea_source\sources"`.
2. Converter os `.class` filtrados para DEX com `d8 --min-api 21` e converter para `.smali` via `apktool d` em pasta temporária.
3. Copiar os `.smali` gerados para `work_apk/smali/.../honda/raise/` e `work_apk/smali_classes2/.../manager/nwd/`.
4. Reempacotar com `apktool b work_apk`, alinhar com `zipalign -f -p 4` e assinar/verificar com `apksigner`.

O passo a passo completo em PowerShell está documentado em [`AGENTS.md`](./AGENTS.md).

---

## Licença

Este projeto é distribuído sob a licença **GNU General Public License v3.0 or later (`GPL-3.0-or-later`)** — consulte o arquivo [`LICENSE`](./LICENSE).
