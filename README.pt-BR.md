# nwd-canallinone

**Ajustes para o APK de CAN bus (`CanAllInOne`) das centrais multimídia NWD (Nowada).**

[English](./README.md) | **Português** | [Español](./README.es.md) | [Русский](./README.ru.md)

Ajustes em Java no serviço CAN (`CanAllInOne.apk`, pacote `com.nwd.can.setting`) das centrais multimídia Android **NWD (Nowada)**, para corrigir e estender a integração entre a central, a caixinha CAN e o painel original do carro (por exemplo o **i-MID** da Honda).

O projeto **não é específico de uma caixinha ou de um carro**. O APK da NWD traz dezenas de perfis de veículo e de protocolos de caixinha (Raise, Hiworld, Xinbas, Oudi e outros), e a ideia é manter aqui os ajustes por perfil, cada um isolado e documentado. Hoje só existe um perfil ajustado:

| Perfil | Caixinha / protocolo | Classe patchada | Estado |
|---|---|---|---|
| Honda Civic 2012–2015 High (`carversion_honda_civic_2012_14_h`) | Raise `RAISE_2E`, 38400 bps | `honda.raise.CanManager` | Ativo (K4811 + RZ-HD06). Flags e correções recentes de metadados ainda sem teste em campo |

Novos perfis entram da mesma forma: classes novas ao lado das existentes, sem alterar outros perfis do APK.

> **Nota para IAs (Gemini, Claude, Codex, etc.):** leia [`AGENTS.md`](./AGENTS.md) (ou [`CLAUDE.md`](./CLAUDE.md)) antes de alterar qualquer código. Todo o fluxo de patch é **100% em Java** — nunca edite arquivos `.smali` manualmente.

---

## Escopo e regras do projeto

- **Só os ajustes entram aqui:** os arquivos Java alterados, os stubs para compilar isoladamente e a documentação. O APK original, o APK gerado, o `work_apk/` e as chaves de assinatura não são versionados.
- **Um perfil por vez:** uma mudança em um perfil (por exemplo `honda/raise`) não deve alterar o protocolo de outros perfis nem o comportamento comum do APK, a não ser que isso seja explícito e testado.
- **Recursos experimentais ficam atrás de flag** (arquivo vazio em `Download/`) e vêm desligados, até serem validados no carro.
- **Evidência antes de afirmar:** o que foi confirmado em campo ou no código fica separado do que é hipótese. Os testes offline (relógio simulado e UART gravadora) não substituem o teste na central.

---

## Perfil atual: Honda Civic 2012–2015 High (`RAISE_2E`)

Foco na integração com o computador de bordo **i-MID**.

### O que este perfil resolve

As centrais NWD originais exibiam apenas mídia nativa (pendrive/rádio nativo) na tela **i-MID** do Civic e possuíam falhas de protocolo/estado ao usar apps modernos:

1. **Spotify, YouTube, YouTube Music e players Android via `MediaSession`**
   - Captura metadados em tempo real via `MediaSessionManager` ([`MediaSessionWatcher.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/MediaSessionWatcher.java)).
   - Envia tags ID3 (`0xCB`, UTF-16LE limitado a 30 bytes para preservar o terminador `00 00`) na sequência nativa esperada pelo i-MID (`Título → Álbum → Artista → "   "`), sem loop de redesenho de 8s que fazia o texto piscar ou falhar.
   - Atualiza sempre que **título, álbum ou artista** mudam (corrige vídeos do YouTube onde canal e título chegam em eventos separados).
   - Ignora sessões pausadas. Bluetooth Music e chamadas nunca são sobrescritos. Um metadado em segundo plano ainda pode assumir a tela de Rádio/AUX/CD; para impedir isso há a flag opcional `can_media_nohijack.on` (desligada por padrão).
   - Mantém artista e álbum quando a mesma faixa chega com campos vazios, e ignora sobrescritas atrasadas do player NWD/AVRCP no `MediaInfo` da sessão (desligável com `can_mediafix.off`).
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

### Flags (arquivos vazios em `Download/` da central)

| Arquivo | Efeito | Padrão |
|---|---|---|
| `can_btname.on` | **Experimental.** Em Bluetooth Music, envia um único `0xCB` tipo 1 (ASCII) com o nome do celular 400 ms depois de `C0 0B 30`. A hipótese de que isso mostre o nome no i-MID **não foi validada no carro**, e o `AGENTS.md` registra que `0xC3`/`0xCB` na fonte 21 já travou a caixinha. | Desligado |
| `can_btname.off` | Força desligado (vence `can_btname.on`). | — |
| `can_mediafix.off` | Desliga as correções de metadados (manter campos, snapshot, chave de dedup normalizada). | Correções ligadas |
| `can_media_nohijack.on` | Impede que metadados em segundo plano tomem a tela de Rádio/AUX/CD. | Desligado |

### Diagnóstico em campo

`Download/can_monitor.log` recebe as tags `SRC`, `TX_SRC`, `TX_ID3`, `TX_BT`, `TX_MEDIA`, `TX_BTNAME` e `MEDIA_RX` / `MEDIA_FILTER` / `MEDIA_STATE` / `MEDIA_QUEUE` / `MEDIA_TX` / `MEDIA_RESET`. Os `MEDIA_*` usam um ID sequencial e registram só tamanho e hash curto do texto, para ligar um metadado recebido aos frames efetivamente transmitidos.

---

## Estrutura do repositório

Perfil `honda/raise` (os demais perfis do APK não são alterados):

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

## GitHub Actions (build e release na nuvem)

O workflow [`build-apk.yml`](./.github/workflows/build-apk.yml) executa o mesmo processo do build local: `scripts/build.sh` (javac → d8 → apktool → zipalign → `apksigner`, **somente v1 + v2**) e `scripts/release.sh` (**pré-release** no GitHub com o APK e o `.sha256`).

- **Manual:** Actions → *Build and release APK* → *Run workflow* (nota, *stable*, *publish*). Desmarque *publish* para só compilar; o APK fica como artefato do workflow por 30 dias.
- **Automático:** **todo push em `main`** compila o APK e, se o build passar, publica como pré-release (tag `v<AAAA.MM.DD>-<sha curto>`). Build com falha não publica nada.
- As releases são pré-release, a menos que *stable* seja marcado. Não marque como estável antes de testar no carro.

**Configuração única** (Settings → Secrets and variables → Actions → *New repository secret*):

| Secret | Valor |
|---|---|
| `PLATFORM_PK8_B64` | `base64 -w0 tools/platform.pk8` |
| `PLATFORM_X509_B64` | `base64 -w0 tools/platform.x509.pem` |
| `STOCK_APK_URL` | URL da API do `CanAllInOne.apk` **original** da NWD (SHA-256 `fb43c607…8a92`, conferido pelo build). Aqui é um asset da **release em rascunho privada `stock-apk`** (visível só para quem tem escrita): `https://api.github.com/repos/<dono>/<repo>/releases/assets/<id>`. **Nunca publique esse rascunho.** |
| `STOCK_APK_TOKEN` | opcional; token para o download. Se vazio, o workflow usa o próprio token, que consegue ler o rascunho. |

Confira também Settings → Actions → General → *Workflow permissions* = *Read and write*. Enquanto os secrets não existirem, o workflow falha informando qual está faltando.

O APK da nuvem é o APK original decodificado do zero mais as 5 classes alteradas. Ele pode diferir de um APK feito num `work_apk/` local antigo que tenha alterações extras em outros perfis.

---

## Licença

Este projeto é distribuído sob a licença **GNU General Public License v3.0 or later (`GPL-3.0-or-later`)** — consulte o arquivo [`LICENSE`](./LICENSE).
