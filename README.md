# nwd-canallinone

**Adjustments for the CAN bus APK (`CanAllInOne`) of NWD (Nowada) Android head units.**

**English** | [Português](./README.pt-BR.md) | [Español](./README.es.md) | [Русский](./README.ru.md)

Java changes to the CAN service (`CanAllInOne.apk`, package `com.nwd.can.setting`) of **NWD (Nowada)** Android head units, to fix and extend the integration between the head unit, the CAN box and the car's original display (for example the Honda **i-MID**).

This project is **not tied to one CAN box or one car**. The NWD APK ships dozens of vehicle profiles and CAN box protocols (Raise, Hiworld, Xinbas, Oudi and others). The goal is to keep the adjustments here per profile, each one isolated and documented. Only one profile has been adjusted so far:

| Profile | CAN box / protocol | Patched class | Status |
|---|---|---|---|
| Honda Civic 2012–2015 High (`carversion_honda_civic_2012_14_h`) | Raise `RAISE_2E`, 38400 bps | `honda.raise.CanManager` | Active (K4811 + RZ-HD06). Recent flags and metadata fixes are not yet tested in the car |

New profiles are added the same way: new classes next to the existing ones, without changing other profiles of the APK.

> **Note for AIs (Gemini, Claude, Codex, etc.):** read [`AGENTS.md`](./AGENTS.md) (or [`CLAUDE.md`](./CLAUDE.md)) before changing any code. The whole patch flow is **100% Java**. Never edit `.smali` files by hand. Those two files are written in Portuguese.

---

## Scope and project rules

- **Only the adjustments live here:** the changed Java files, the stubs used to compile them in isolation, and the documentation. The original APK, the generated APK, `work_apk/` and the signing keys are not versioned.
- **One profile at a time:** a change to one profile (for example `honda/raise`) must not alter the protocol of other profiles or the shared behavior of the APK, unless that is explicit and tested.
- **Experimental features sit behind a flag** (an empty file in `Download/`) and ship disabled until they are validated in the car.
- **Evidence before claims:** what was confirmed in the field or in the code is kept apart from what is a hypothesis. Offline tests (simulated clock and a recording UART) do not replace testing on the head unit.

---

## Current profile: Honda Civic 2012–2015 High (`RAISE_2E`)

Focused on the integration with the on-board display, the **i-MID**.

### What this profile fixes

The stock NWD head units only showed native media (USB/native radio) on the Civic **i-MID** and had protocol/state bugs with modern apps:

1. **Spotify, YouTube, YouTube Music and other Android players via `MediaSession`**
   - Captures metadata in real time through `MediaSessionManager` ([`MediaSessionWatcher.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/MediaSessionWatcher.java)).
   - Sends ID3 tags (`0xCB`, UTF-16LE capped at 30 bytes to keep the `00 00` terminator) in the sequence the i-MID expects (`Title → Album → Artist → "   "`), without the 8 s redraw loop that made the text flicker or fail.
   - Updates whenever the **title, album or artist** changes (fixes YouTube videos where channel and title arrive in separate events).
   - Ignores paused sessions. Bluetooth Music and calls are never overwritten. A background metadata update can still take over the Radio/AUX/CD screen; the optional flag `can_media_nohijack.on` prevents that (off by default).
   - Keeps artist and album when the same track arrives with empty fields, and ignores late overwrites of the session's `MediaInfo` by the NWD player/AVRCP (can be turned off with `can_mediafix.off`).
2. **Radio without resetting the station**
   - Deduplication in `onCanSourceChange(4)` and blocking of idle Bluetooth `0xC3` packets when there is no active call (`mLastSource != -125`), so the station shown on the i-MID is not reset when the head unit wakes up or the phone reconnects.
3. **BT Music (`0B 30`), AUX and CD/DVD on the i-MID**
   - **BT Music (`21`)**: restored to the native mode `(11, 48)` (`0B 30`) without sending `0xC3`/`0xCB` (which froze the Raise box), and protected from being overwritten by `MediaSessionWatcher`.
   - **AUX (`9`, `31`) and CD/DVD (`5`)**: mapped in [`CanSourceManager.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/CanSourceManager.java) and routed in [`CanManager.java`](./rea_source/sources/com/nwd/can/service/impl/carcase/honda/raise/CanManager.java) to `(7, 48)` (AUX) and `(2, 16)` (CD/DVD).
4. **Clock (`0xC6 0x50`) without an invalid date frame**
   - Removed the `0xC6 0x51` frame (in the Civic Raise protocol it is a remote-window command, not a date). The Civic 2012–2015 High sets the clock through `0xC6 0x50`.
5. **Exception hardening and field log (`can_monitor.log`)**
   - Null guards, safe copies of listener lists (`ArrayList`) and `try/catch` in UART, RX, `BroadcastReceiver` and `MediaSession` callbacks.
   - [`CanMonitorLogger.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/CanMonitorLogger.java) writes lean diagnostic logs to `Download/can_monitor.log` on the head unit.

### Flags (empty files in the head unit's `Download/`)

| File | Effect | Default |
|---|---|---|
| `can_btname.on` | **Experimental.** In Bluetooth Music, sends a single `0xCB` type 1 frame (ASCII) with the phone name 400 ms after `C0 0B 30`. The hypothesis that this shows the name on the i-MID is **not validated in the car**, and `AGENTS.md` records that `0xC3`/`0xCB` on source 21 has frozen the box before. | Off |
| `can_btname.off` | Forces it off (wins over `can_btname.on`). | — |
| `can_mediafix.off` | Turns the metadata fixes off (keep fields, snapshot, normalized dedup key). | Fixes on |
| `can_media_nohijack.on` | Stops background metadata from taking over the Radio/AUX/CD screen. | Off |

### Field diagnostics

`Download/can_monitor.log` receives the tags `SRC`, `TX_SRC`, `TX_ID3`, `TX_BT`, `TX_MEDIA`, `TX_BTNAME` and `MEDIA_RX` / `MEDIA_FILTER` / `MEDIA_STATE` / `MEDIA_QUEUE` / `MEDIA_TX` / `MEDIA_RESET`. The `MEDIA_*` tags carry a sequential id and log only the length and a short hash of the text, so a received metadata update can be matched to the frames actually transmitted.

---

## Repository layout

Profile `honda/raise` (other profiles of the APK are not changed):

- `rea_source/sources/com/nwd/can/service/impl/carcase/honda/raise/`
  - `CanManager.java`: main manager of the `carversion_honda_civic_2012_14_h` profile (`classes.dex`).
  - `CanProtocalUtil.java`: serialization/parsing of Raise `2E` frames (`0xC0`, `0xC2`, `0xC3`, `0xC6`, `0xCB`, etc.).
- `rea_source/sources/com/nwd/can/service/impl/manager/nwd/`
  - `CanSourceManager.java`: Android source management, NWD intents and Bluetooth (`classes2.dex`).
  - `MediaSessionWatcher.java`: `MediaSession` observer and playback progress (`classes2.dex`).
  - `CanMonitorLogger.java`: logger for `Download/can_monitor.log` (`classes2.dex`).
- `stubs/`: minimal stubs to compile the changed files in isolation, without the whole JADX-decompiled code.
- `AGENTS.md` / `CLAUDE.md`: technical working guide for AI agents (in Portuguese).

> **Local folders kept out of Git (`.gitignore`):** `APK_ORIGINAL/`, `APK_PATCHED/`, `work_apk/`, `tools/` (`apktool`, `jadx`) and the `*.pk8`/`*.pem` keys are not versioned, to keep the repository small and safe.

---

## Building the APK locally

Prerequisites on your machine (not included in Git):
- JDK 8+ (`javac`)
- Android SDK Build-Tools (`d8`, `zipalign`, `apksigner`) and `android.jar`
- `tools/apktool_3.0.3.jar`
- `work_apk/` decoded from `APK_ORIGINAL/CanAllInOne.apk`
- Signing keys (`tools/platform.pk8` and `tools/platform.x509.pem`)

Short flow:
1. Compile the 5 Java files with `javac -J-Xss8m -source 1.8 -target 1.8 -sourcepath "stubs;rea_source\sources"`.
2. Convert the filtered `.class` files to DEX with `d8 --min-api 21`, then to `.smali` with `apktool d` in a temporary folder.
3. Copy the generated `.smali` files to `work_apk/smali/.../honda/raise/` and `work_apk/smali_classes2/.../manager/nwd/`.
4. Repack with `apktool b work_apk`, align with `zipalign -f -p 4`, then sign and verify with `apksigner`.

The full PowerShell walkthrough is in [`AGENTS.md`](./AGENTS.md). On Linux, use `:` instead of `;` in `-sourcepath`/`-classpath`.

---

## GitHub Actions (build and release in the cloud)

The workflow [`build-apk.yml`](./.github/workflows/build-apk.yml) runs the same process as local: `scripts/build.sh` (javac → d8 → apktool → zipalign → `apksigner`, **v1 + v2 only**) and `scripts/release.sh` (GitHub **pre-release** with the APK and its `.sha256`).

- **Manual:** Actions → *Build and release APK* → *Run workflow* (release note, *stable*, *publish*). Untick *publish* to only build; the APK is kept as a workflow artifact for 30 days.
- **Automatic:** **every push to `main`** builds the APK and, if the build succeeds, publishes it as a pre-release (tag `v<YYYY.MM.DD>-<short sha>`). A failed build publishes nothing.
- Releases are pre-releases unless *stable* is ticked. Do not mark one stable before testing it in the car.

**One-time setup** (Settings → Secrets and variables → Actions → *New repository secret*):

| Secret | Value |
|---|---|
| `PLATFORM_PK8_B64` | `base64 -w0 tools/platform.pk8` |
| `PLATFORM_X509_B64` | `base64 -w0 tools/platform.x509.pem` |
| `STOCK_APK_URL` | API URL of the **stock** NWD `CanAllInOne.apk` (SHA-256 `fb43c607…8a92`, checked by the build). Here it is an asset of the **private draft release `stock-apk`** (visible only to people with write access): `https://api.github.com/repos/<owner>/<repo>/releases/assets/<id>`. **Never publish that draft.** |
| `STOCK_APK_TOKEN` | optional; bearer token for the download. If empty, the workflow uses its own token, which can read the draft. |

Also check Settings → Actions → General → *Workflow permissions* = *Read and write*. Until the secrets exist, the workflow fails with a message saying which one is missing.

The cloud APK is the stock APK from a fresh decode plus the 5 patched classes. It can differ from an APK built on a long-lived local `work_apk/` that holds extra changes in other profiles.

---

## License

This project is distributed under the **GNU General Public License v3.0 or later (`GPL-3.0-or-later`)**. See [`LICENSE`](./LICENSE).
