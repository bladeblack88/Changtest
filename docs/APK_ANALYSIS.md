# Разбор архива 112.rar

Дата проверки: 26 декабря 2026 г.

## Результат извлечения

Архив был полностью прочитан и извлечён локально для инвентаризации.

- Записей в архиве: 731 (включая каталоги).
- Извлечённых файлов: 692.
- Суммарный размер извлечённых файлов: 137,457,825 байт.
- Основные каталоги: `res/`, `assets/`, `lib/`, `META-INF/`, `kotlin/`, `okhttp3/`.
- Основные компоненты APK: `AndroidManifest.xml`, `classes.dex`, `resources.arsc`.

Это распакованное содержимое APK, а не оригинальный проект Android Studio. Поэтому наличие этих файлов не означает, что исходный Kotlin/Java-код восстановлен.

## Идентификация приложения

По строкам бинарного AndroidManifest.xml обнаружено:

- Имя: UnisGPT.
- Package ID: `ru.ugrapark.alicegpt`.
- Version name: `2.00.144`.
- Основная Activity: `ru.ugrapark.alicegpt.MainActivity`.
- Также присутствуют компоненты для фоновой работы, кнопки на руле, GPS/радара и диагностики автомобиля.

Manifest хранится в Android binary XML. Полный список разрешений и атрибутов следует подтвердить специализированным декодером AXML; строки ниже — обнаруженные в бинарном файле значения, а не окончательная таблица фактически выданных разрешений.

Обнаруженные группы разрешений/интеграций:
- микрофон, интернет, состояние сети и Wi-Fi;
- геолокация;
- Bluetooth;
- уведомления, автозапуск после перезагрузки, foreground services и wake lock;
- accessibility service, overlay и системные настройки;
- автомобильные разрешения семейства `android.car.permission.*`, включая CAR_INFO и данные двигателя/скорости/энергии.

Эти разрешения нельзя автоматически добавлять в Changtest. Каждое нужно обосновать отдельной функцией и проверить на целевой магнитоле.

## Инвентаризация файлов

В извлечённом наборе:
- 249 XML-ресурсов;
- 177 PNG;
- 121 OGG;
- 19 WEBP;
- 10 BIN;
- 6 нативных библиотек `.so`;
- 4 модели ONNX;
- 5 JavaScript-файлов;
- 4 HTML-файла;
- 4 JSON-файла;
- прочие метаданные, шрифты, лицензии и ресурсы Android.

Наиболее крупные бинарные компоненты:
- `lib/arm64-v8a/libmaps-mobile.so` — около 26.7 МБ;
- `assets/sherpa/encoder.int8.onnx` — около 25.1 МБ;
- `lib/arm64-v8a/libonnxruntime.so` — около 22.2 МБ;
- `assets/local_intent/weights.bin` — около 7.2 МБ;
- `classes.dex` — около 6.1 МБ.

## Подтверждённые по текстовым ресурсам функции

Из справочных HTML-файлов и ресурсов видно, что приложение содержит материалы по следующим функциям:

1. Голосовое управление и локальная модель распознавания намерений.
2. Учёт заправок: добавление, изменение, удаление, история, расход и пробег.
3. Умный климат: сценарии холодного/тёплого запуска, температура, AUTO, обдув, подогревы и таймеры.
4. Погода: отдельный HTML/CSS/JavaScript-интерфейс с прогнозом, картой и панорамами.
5. Инструкция по подключению интернета с телефона.
6. Голосовые модели на базе sherpa-onnx/ONNX.

Это подтверждает наличие соответствующих ресурсов и справочных материалов, но не раскрывает полностью реализацию каждой функции.

## Почему APK нельзя просто превратить в исходный проект

- `classes.dex` содержит байткод, а не исходные Kotlin-файлы.
- `res/` содержит скомпилированные/переименованные ресурсы.
- `resources.arsc` — таблица ресурсов Android.
- `.so` — скомпилированные нативные библиотеки.
- ONNX и BIN — модели/веса, не логика приложения в исходном виде.
- Для полноценного восстановления нужен разбор DEX, binary XML, ресурсов, зависимостей и лицензий.

## Решение для Changtest

Создаём чистый Android-проект с собственным package ID `com.changtest.app`. Функции реализуем отдельными модулями и включаем постепенно. Пока нет подтверждённого протокола и тестов, приложение не отправляет команды автомобилю.

Исходные файлы APK не копируются в рабочую сборку автоматически. Перед переносом кода, моделей, текстов и графики необходимо соблюдать выданное разрешение и все сторонние лицензии из `assets/licenses/`.


## Индекс DEX

Дополнительно разобран заголовок `classes.dex` и таблицы идентификаторов:

- 4,797 определений классов во всём DEX (включая библиотеки).
- 31,428 идентификаторов методов.
- 45,305 строковых идентификаторов.
- 396 классов в пространстве имён приложения `ru.ugrapark.alicegpt`.

По именам классов видны отдельные подсистемы (это индекс символов, не восстановленные исходники):

- Голос: `VoiceAssistantEngine`, `VoiceInteractionController`, `VoiceTalkButton`, `ZipformerSpeechRecognizer`, `LocalSpeech`, `LocalIntentModel`, `LocalIntentRouter`.
- Топливо: `FuelDetector`, `FuelJournalStore`, `FuelMileage`, `FuelInputParser`, `FuelJournalPanel`.
- Климат и прогрев: `ClimateCommandCheck`, `ClimateEventStore`, `ClimateSnapshot`, `WinterModeController`, `EngineWarmUp`, `ManualClimate`, `ManualHeating`.
- Автомобиль и диагностика: `CarControlBridge`, `CarCommandGuard`, `CarService`, `VehicleDiagnosticsActivity`, `VehicleSensorDataSource`, `DashboardCanReader`, `EngineCan`.
- Погода и местоположение: `WeatherPanel`, `WeatherWidget`, `WeatherGps`, `DailyWeatherClient`, `DeviceLocationProvider`.
- Медиа: `YandexMusicClient`, `YandexMusicController`, `RadioController`, `PodcastController`, `IptvController`.
- Системные функции: `SteeringButtonService`, `KeepAliveService`, `AppUpdateManager`, `ActivationController`.

DEX содержит также многочисленные классы AndroidX, Kotlin, Yandex MapKit, sherpa-onnx и других библиотек. По одному имени класса нельзя делать вывод о точной логике или безопасности реализации.


## Повторная проверка переданного ZIP

Дата проверки: 27 декабря 2026 г. Файл `йййй.zip`.

- ZIP успешно открыт; 633 записи, включая каталоги.
- В архиве присутствуют `classes.dex` (6,073,624 байта), `resources.arsc` (598,328 байт), `AndroidManifest.xml` (20,388 байт), 562 файла в `res/` и 56 файлов в `assets/`.
- Это более компактная выборка ресурсов APK; каталогов `lib/` в переданном ZIP нет.
- Таблица строк DEX прочитана напрямую. Это позволяет подтвердить названия классов и строковые константы, но не заменяет декомпиляцию методов и восстановление исходного кода.

### Подтверждённая структура медиамодулей

В DEX найдены следующие классы приложения:

- ТВ: `MainActivityTvKt`, `IptvController`, `IptvPlaylistClient`, `TvCatalogueFilterKt`, `TvFilter`, `TvGroup`, `TvStreamCache`, `TvPlayerViewController`.
- Радио: `MainActivityRadioKt`, `MainActivityRadioUiKt`, `RadioController`, `RadioRecordClient`, `RadioStationLookup`, `RadioLiveSource`, `RadioHlsMetadata`.
- Подкасты: `MainActivityPodcastKt`, `PodcastController`, `PodcastCatalog`, `PodcastFeedClient`, `PodcastFeedParser`, `PodcastStore`, `PodcastSubscription`, `PodcastProgress`, `PodcastEpisode`.
- Музыка: `MainActivityYandexMusicKt`, `MainActivityMusicBrowseKt`, `MainActivityMusicCollectionKt`, `MainActivityMusicAccountKt`, `YandexMusicClient`, `YandexMusicController`, `MusicCollectionCatalog`, `MusicStationQueue`, `MusicPlaybackRestorer`.
- Общие медиакомпоненты: `MainActivityMediaPlaybackKt`, `MainActivityMediaRuntimeKt`, `MediaPlaybackController`, `MediaPlaybackCoordinator`, `MediaRecoveryController`, `MediaStreamController`.

Также обнаружены отдельные классы настроек, кэша, восстановления воспроизведения и состояния музыки. Это подтверждает, что оригинальные медиаразделы существенно сложнее четырёх заглушек текущего Changtest.

### Найденные сетевые маркеры

В строках DEX найдены:
- путь `/rotor/stations/dashboard` и заголовки `Yandex-Music-API`, `X-Yandex-Music-Client` — признаки интеграции с Яндекс Музыкой;
- `Radio Record HTTP` и сообщения об ответе Radio Record;
- поля `feedUrl`, `episodes`, `stationId`, `streamUrl`, `fallbackStreamUrl`, `tvCache`, `radioStations`;
- действия `OPEN_TV`, `OPEN_RADIO`, `OPEN_PODCAST`, `OPEN_MUSIC`, `PLAY_PODCAST`, `PLAY_RADIO`.

Найденный путь API не следует считать полным адресом сервера или готовым публичным API. Полные адреса, параметры запросов, авторизация и форматы каталогов ещё требуют привязки к конкретным классам и проверке.

### Что исключается из Changtest

В ZIP присутствуют локальные модели намерений и sherpa ONNX для голосовой подсистемы, а также ресурсы погоды и справочные HTML по климату/топливу/Wi-Fi. Они не нужны для согласованной версии Changtest и не включаются в медиапроект.

### Следующий этап

Приоритет дальнейшего анализа: восстановить структуру экранов `MainActivityTvKt`, `MainActivityRadioKt`, `MainActivityPodcastKt`, `MainActivityYandexMusicKt`, затем связать контроллеры и сетевые клиенты с реальными источниками данных. Точный UI и сетевые контракты пока не считаются восстановленными.
