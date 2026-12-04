# nwd-canallinone

**Доработки APK CAN-шины (`CanAllInOne`) для Android-магнитол NWD (Nowada).**

[English](./README.md) | [Português](./README.pt-BR.md) | [Español](./README.es.md) | **Русский**

Изменения на Java в CAN-сервисе (`CanAllInOne.apk`, пакет `com.nwd.can.setting`) Android-магнитол **NWD (Nowada)**. Они исправляют и расширяют взаимодействие между магнитолой, CAN-боксом и штатным дисплеем автомобиля (например, **i-MID** у Honda).

Проект **не привязан к одному CAN-боксу или одному автомобилю**. В APK от NWD входят десятки профилей автомобилей и протоколов CAN-боксов (Raise, Hiworld, Xinbas, Oudi и другие). Идея в том, чтобы хранить здесь доработки по профилям, каждую изолированно и с документацией. Пока доработан только один профиль:

| Профиль | CAN-бокс / протокол | Изменяемый класс | Состояние |
|---|---|---|---|
| Honda Civic 2012–2015 High (`carversion_honda_civic_2012_14_h`) | Raise `RAISE_2E`, 38400 бод | `honda.raise.CanManager` | Рабочий (K4811 + RZ-HD06). Недавние флаги и исправления метаданных в автомобиле ещё не проверены |

Новые профили добавляются так же: новые классы рядом с существующими, без изменения других профилей APK.

> **Заметка для ИИ (Gemini, Claude, Codex и др.):** прочитайте [`AGENTS.md`](./AGENTS.md) (или [`CLAUDE.md`](./CLAUDE.md)) перед любым изменением кода. Весь процесс патчинга ведётся **только на Java**: никогда не правьте `.smali`-файлы вручную. Эти два файла написаны на португальском.

---

## Область и правила проекта

- **Здесь хранятся только доработки:** изменённые Java-файлы, заглушки (stubs) для их изолированной компиляции и документация. Исходный APK, собранный APK, `work_apk/` и ключи подписи в репозиторий не попадают.
- **Один профиль за раз:** изменение одного профиля (например, `honda/raise`) не должно менять протокол других профилей и общее поведение APK, если это явно не указано и не проверено.
- **Экспериментальные функции включаются флагом** (пустой файл в `Download/`) и по умолчанию отключены, пока не проверены в автомобиле.
- **Сначала доказательства, потом выводы:** то, что подтверждено в поле или в коде, отделено от гипотез. Офлайн-тесты (имитация времени и записывающий UART) не заменяют проверку на магнитоле.

---

## Текущий профиль: Honda Civic 2012–2015 High (`RAISE_2E`)

Основное внимание — интеграции с бортовым дисплеем **i-MID**.

### Что решает этот профиль

Штатные магнитолы NWD показывали на **i-MID** Civic только встроенные источники (USB/штатное радио) и имели ошибки протокола и состояний при работе с современными приложениями:

1. **Spotify, YouTube, YouTube Music и другие Android-плееры через `MediaSession`**
   - Получает метаданные в реальном времени через `MediaSessionManager` ([`MediaSessionWatcher.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/MediaSessionWatcher.java)).
   - Отправляет ID3-теги (`0xCB`, UTF-16LE, не более 30 байт, чтобы сохранить терминатор `00 00`) в той последовательности, которую ожидает i-MID (`Название → Альбом → Исполнитель → "   "`), без 8-секундного цикла перерисовки, из-за которого текст мигал или не отображался.
   - Обновляется при каждом изменении **названия, альбома или исполнителя** (исправляет случаи с видео на YouTube, когда канал и название приходят в разных событиях).
   - Игнорирует сессии на паузе. Bluetooth Music и звонки никогда не перезаписываются. Метаданные из фонового приложения всё ещё могут занять экран Радио/AUX/CD; этому препятствует необязательный флаг `can_media_nohijack.on` (по умолчанию выключен).
   - Сохраняет исполнителя и альбом, если тот же трек приходит с пустыми полями, и игнорирует запоздалые перезаписи `MediaInfo` сессии со стороны плеера NWD/AVRCP (отключается файлом `can_mediafix.off`).
2. **Радио без сброса станции**
   - Дедупликация в `onCanSourceChange(4)` и блокировка холостых пакетов Bluetooth `0xC3`, когда нет активного звонка (`mLastSource != -125`), чтобы станция на i-MID не сбрасывалась при пробуждении магнитолы или переподключении телефона.
3. **BT Music (`0B 30`), AUX и CD/DVD на i-MID**
   - **BT Music (`21`)**: возвращён штатный режим `(11, 48)` (`0B 30`) без отправки `0xC3`/`0xCB` (они подвешивали бокс Raise), защищён от перезаписи со стороны `MediaSessionWatcher`.
   - **AUX (`9`, `31`) и CD/DVD (`5`)**: сопоставлены в [`CanSourceManager.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/CanSourceManager.java) и направлены в [`CanManager.java`](./rea_source/sources/com/nwd/can/service/impl/carcase/honda/raise/CanManager.java) как `(7, 48)` (AUX) и `(2, 16)` (CD/DVD).
4. **Часы (`0xC6 0x50`) без некорректного кадра даты**
   - Удалена отправка `0xC6 0x51` (в протоколе Raise для Civic это команда дистанционного управления стёклами, а не дата). Civic 2012–2015 High устанавливает время через `0xC6 0x50`.
5. **Защита от исключений и журнал в поле (`can_monitor.log`)**
   - Проверки на `null`, безопасные копии списков слушателей (`ArrayList`) и `try/catch` в обратных вызовах UART, RX, `BroadcastReceiver` и `MediaSession`.
   - [`CanMonitorLogger.java`](./rea_source/sources/com/nwd/can/service/impl/manager/nwd/CanMonitorLogger.java) пишет компактные диагностические записи в `Download/can_monitor.log` на магнитоле.

### Флаги (пустые файлы в `Download/` на магнитоле)

| Файл | Действие | По умолчанию |
|---|---|---|
| `can_btname.on` | **Экспериментально.** В Bluetooth Music отправляет один кадр `0xCB` типа 1 (ASCII) с именем телефона через 400 мс после `C0 0B 30`. Гипотеза, что это покажет имя на i-MID, **в автомобиле не подтверждена**, а в `AGENTS.md` отмечено, что `0xC3`/`0xCB` на источнике 21 уже подвешивали бокс. | Выключено |
| `can_btname.off` | Принудительно выключает (приоритетнее `can_btname.on`). | — |
| `can_mediafix.off` | Отключает исправления метаданных (сохранение полей, снимок, нормализованный ключ дедупликации). | Исправления включены |
| `can_media_nohijack.on` | Не даёт фоновым метаданным занять экран Радио/AUX/CD. | Выключено |

### Диагностика в поле

В `Download/can_monitor.log` пишутся теги `SRC`, `TX_SRC`, `TX_ID3`, `TX_BT`, `TX_MEDIA`, `TX_BTNAME` и `MEDIA_RX` / `MEDIA_FILTER` / `MEDIA_STATE` / `MEDIA_QUEUE` / `MEDIA_TX` / `MEDIA_RESET`. Теги `MEDIA_*` содержат порядковый номер и записывают только длину и короткий хеш текста, чтобы связать полученные метаданные с реально переданными кадрами.

---

## Структура репозитория

Профиль `honda/raise` (остальные профили APK не изменяются):

- `rea_source/sources/com/nwd/can/service/impl/carcase/honda/raise/`
  - `CanManager.java` — основной менеджер профиля `carversion_honda_civic_2012_14_h` (`classes.dex`).
  - `CanProtocalUtil.java` — сериализация и разбор кадров Raise `2E` (`0xC0`, `0xC2`, `0xC3`, `0xC6`, `0xCB` и др.).
- `rea_source/sources/com/nwd/can/service/impl/manager/nwd/`
  - `CanSourceManager.java` — управление источниками Android, intent'ы NWD и Bluetooth (`classes2.dex`).
  - `MediaSessionWatcher.java` — наблюдатель за `MediaSession` и прогрессом воспроизведения (`classes2.dex`).
  - `CanMonitorLogger.java` — логгер в `Download/can_monitor.log` (`classes2.dex`).
- `stubs/` — минимальные заглушки для изолированной компиляции изменённых файлов без всего кода, декомпилированного JADX.
- `AGENTS.md` / `CLAUDE.md` — технические инструкции для ИИ-агентов (на португальском).

> **Локальные папки вне Git (`.gitignore`):** `APK_ORIGINAL/`, `APK_PATCHED/`, `work_apk/`, `tools/` (`apktool`, `jadx`) и ключи `*.pk8`/`*.pem` не версионируются, чтобы репозиторий оставался лёгким и безопасным.

---

## Локальная сборка APK

Требования на вашем компьютере (в Git не входят):
- JDK 8+ (`javac`)
- Android SDK Build-Tools (`d8`, `zipalign`, `apksigner`) и `android.jar`
- `tools/apktool_3.0.3.jar`
- `work_apk/`, декомпилированный из `APK_ORIGINAL/CanAllInOne.apk`
- Ключи подписи (`tools/platform.pk8` и `tools/platform.x509.pem`)

Краткий порядок:
1. Скомпилировать 5 Java-файлов: `javac -J-Xss8m -source 1.8 -target 1.8 -sourcepath "stubs;rea_source\sources"`.
2. Преобразовать отфильтрованные `.class` в DEX командой `d8 --min-api 21`, затем в `.smali` через `apktool d` во временной папке.
3. Скопировать полученные `.smali` в `work_apk/smali/.../honda/raise/` и `work_apk/smali_classes2/.../manager/nwd/`.
4. Пересобрать через `apktool b work_apk`, выровнять `zipalign -f -p 4`, подписать и проверить `apksigner`.

Полная пошаговая инструкция для PowerShell есть в [`AGENTS.md`](./AGENTS.md). В Linux в `-sourcepath`/`-classpath` используйте `:` вместо `;`.

---

## GitHub Actions (сборка и релиз в облаке)

Workflow [`build-apk.yml`](./.github/workflows/build-apk.yml) выполняет тот же процесс, что и локальная сборка: `scripts/build.sh` (javac → d8 → apktool → zipalign → `apksigner`, **только v1 + v2**) и `scripts/release.sh` (**пре-релиз** на GitHub с APK и файлом `.sha256`).

- **Вручную:** Actions → *Build and release APK* → *Run workflow* (заметка, *stable*, *publish*). Снимите *publish*, чтобы только собрать; APK сохраняется как артефакт workflow на 30 дней.
- **Автоматически:** **каждый push в `main`** собирает APK и, если сборка успешна, публикует его как пре-релиз (тег `v<ГГГГ.ММ.ДД>-<короткий sha>`). Неудачная сборка ничего не публикует.
- Релизы выходят как пре-релизы, если не отмечено *stable*. Не отмечайте релиз стабильным до проверки в автомобиле.

**Разовая настройка** (Settings → Secrets and variables → Actions → *New repository secret*):

| Secret | Значение |
|---|---|
| `PLATFORM_PK8_B64` | `base64 -w0 tools/platform.pk8` |
| `PLATFORM_X509_B64` | `base64 -w0 tools/platform.x509.pem` |
| `STOCK_APK_URL` | URL API для **оригинального** `CanAllInOne.apk` от NWD (SHA-256 `fb43c607…8a92`, проверяется при сборке). Здесь это asset **приватного черновика релиза `stock-apk`** (виден только тем, у кого есть права на запись): `https://api.github.com/repos/<владелец>/<репо>/releases/assets/<id>`. **Никогда не публикуйте этот черновик.** |
| `STOCK_APK_TOKEN` | необязательно; токен для скачивания. Если пусто, workflow использует собственный токен, который может читать черновик. |

Также проверьте Settings → Actions → General → *Workflow permissions* = *Read and write*. Пока секретов нет, workflow завершается ошибкой с указанием, какого не хватает.

APK из облака — это оригинальный APK, декомпилированный с нуля, плюс 5 изменённых классов. Он может отличаться от APK, собранного на давно существующем локальном `work_apk/` с дополнительными правками в других профилях.

---

## Лицензия

Проект распространяется по лицензии **GNU General Public License v3.0 or later (`GPL-3.0-or-later`)**. См. [`LICENSE`](./LICENSE).
