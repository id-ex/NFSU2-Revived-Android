package io.mininxd.nfsu2;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Launcher and overlay UI translation. The English text in the code is the key; when the
 * system language has a table here, the translated text is shown, otherwise the key itself.
 */
final class Tr {
    private Tr() {}

    private static final Map<String, String> RU = new HashMap<>();

    static String t(String text) {
        if (text == null || !"ru".equals(Locale.getDefault().getLanguage())) return text;
        String translated = RU.get(text);
        return translated != null ? translated : text;
    }

    /** {@link #t} for the format, then String.format; String arguments are looked up too. */
    static String f(String format, Object... args) {
        Object[] shown = args.clone();
        for (int i = 0; i < shown.length; i++) if (shown[i] instanceof String) shown[i] = t((String) shown[i]);
        return String.format(Locale.getDefault(), t(format), shown);
    }

    static String[] all(String[] texts) {
        String[] out = new String[texts.length];
        for (int i = 0; i < texts.length; i++) out[i] = t(texts[i]);
        return out;
    }

    private static void ru(String en, String ru) { RU.put(en, ru); }

    static {
        // Main screen
        ru("Need for Speed: Underground 2 · Recompiled", "Need for Speed: Underground 2 · порт mininxd · русская версия id-ex");
        ru("GAME FILES", "ФАЙЛЫ ИГРЫ");
        ru("Choose Game Folder", "Выбрать папку игры");
        ru("Change Game Folder", "Сменить папку игры");
        ru("PLAY", "ИГРАТЬ");
        ru("GRAPHICS PRESET", "ПРЕСЕТ ГРАФИКИ");
        ru("Performance", "Быстро");
        ru("Balanced", "Баланс");
        ru("Original", "Оригинал");
        ru("Custom", "Свой");
        ru("Allow access to internal storage/nfsu2", "Разрешить доступ к памяти (nfsu2)");
        ru("Download Game Data", "Скачать данные игры");
        ru("Install Game Data (Found in /sdcard/cache)", "Установить данные игры (найдены в /sdcard/cache)");
        ru("Download & Install Game Data", "Скачать и установить данные игры");
        ru("SETTINGS", "НАСТРОЙКИ");
        ru("SPEED2.EXE not found in %s", "SPEED2.EXE не найден в %s");
        ru("Extracting bundled game files...", "Распаковка встроенных файлов игры…");
        ru("Connecting to download game files...", "Подключение для загрузки файлов игры…");
        ru("Downloading: %d%% (%d/%d MB)", "Загрузка: %d%% (%d/%d МБ)");
        ru("Downloading: %d MB", "Загрузка: %d МБ");
        ru("Extracting game files to internal storage...", "Распаковка файлов игры во внутреннюю память…");
        ru("Game files installed successfully!", "Файлы игры установлены!");
        ru("Installation error: %s", "Ошибка установки: %s");

        // Settings list
        ru("Vulkan Driver", "Драйвер Vulkan");
        ru("System default", "Системный");
        ru("Check driver", "Проверить драйвер");
        ru("GPU, graphics API & driver info", "GPU, графический API и драйвер");
        ru("Game Location", "Папка игры");
        ru("Default", "По умолчанию");
        ru("Language", "Язык игры");
        ru("Online Server", "Онлайн-сервер");
        ru(" (%d roaming)", " (%d в свободной езде)");
        ru(" (%d online)", " (%d онлайн)");
        ru("Update Channel", "Канал обновлений");
        ru("Stable", "Стабильный");
        ru("Beta", "Бета");
        ru("Check for updates", "Проверить обновления");
        ru("Checking GitHub (%s)…", "Проверка GitHub (%s)…");
        ru("Version %s", "Версия %s");
        ru("Report an issue", "Сообщить о проблеме");
        ru("GitHub issue / diagnostic ZIP", "Issue на GitHub / ZIP диагностики");
        ru("No languages found in %s.", "В %s не найдено ни одного языка.");

        // Game options (GameOptions.ALL)
        ru("Graphics API", "Графический API");
        ru("Auto", "Авто");
        ru("Internal Resolution", "Внутреннее разрешение");
        ru("Draw Distance", "Дальность прорисовки");
        ru("Ultra Performance", "Очень быстро");
        ru("Extended", "Дальняя");
        ru("FPS Limit", "Лимит FPS");
        ru("Uncapped", "Без лимита");
        ru("Display Logs", "Вывод логов");
        ru("Off", "Выкл");
        ru("On", "Вкл");
        ru("Compact", "Кратко");
        ru("Full", "Полностью");
        ru("Widescreen HUD", "Широкоэкранный HUD");
        ru("Minimap", "Миникарта");
        ru("Top left", "Слева сверху");
        ru("Bottom left (original)", "Слева снизу (оригинал)");
        ru("Gamepad Layout", "Раскладка геймпада");
        ru("Default Xbox", "Xbox (по умолчанию)");
        ru("PS2 style", "Как на PS2");

        // Dialog buttons
        ru("OK", "ОК");
        ru("Cancel", "Отмена");
        ru("Save", "Сохранить");
        ru("Reset", "Сбросить");
        ru("Clear", "Очистить");
        ru("Back", "Назад");
        ru("Done", "Готово");
        ru("Close", "Закрыть");
        ru("Apply", "Применить");
        ru("Exit", "Выйти");
        ru("Select All", "Выбрать все");
        ru("Clear All", "Снять все");
        ru("Reset Defaults", "По умолчанию");

        // What's new and updates
        ru("Updated to version %s!", "Обновлено до версии %s!");
        ru("Loading what's new…", "Загрузка списка изменений…");
        ru("View on GitHub", "Открыть на GitHub");
        ru("Could not load what's new (offline or not published yet). You can view them on GitHub.",
                "Не удалось загрузить список изменений (нет сети или он ещё не опубликован). Его можно посмотреть на GitHub.");
        ru("Updates", "Обновления");
        ru("You have version %s (%s channel).\nThere is no newer version on GitHub.",
                "У вас версия %s (канал «%s»).\nБолее новой версии на GitHub нет.");
        ru("Pre-Release", "пре-релиз");
        ru("Release", "релиз");
        ru("New %s available: %s", "Доступен новый %s: %s");
        ru("Channel: %s\n\nYou can download it from GitHub or keep playing with this version. Install the APK over "
                        + "the current one to preserve your saves and settings.",
                "Канал: %s\n\nМожно скачать его с GitHub или продолжить играть на этой версии. Устанавливайте APK поверх "
                        + "текущего, чтобы сохранились сейвы и настройки.");
        ru("Update", "Обновить");
        ru("Don't show again", "Больше не показывать");
        ru("Later", "Позже");
        ru("Could not query GitHub. Check your connection and try again later.",
                "Не удалось связаться с GitHub. Проверьте подключение и попробуйте позже.");

        // Language, cheats, extra options
        ru("Cheat Codes", "Чит-коды");
        ru("NFSU2 Extra Options (ExOpts Team)", "NFSU2 Extra Options (ExOpts Team)");

        // Online server, room, crew
        ru("Online server", "Онлайн-сервер");
        ru("Server for EA Nation and Free Roam multiplayer. Default: eahub.eu (Free Roam uses adhoc.eahub.eu). Custom servers use the exact host entered.",
                "Сервер для EA Nation и мультиплеера Free Roam. По умолчанию: eahub.eu (Free Roam использует adhoc.eahub.eu). Для своего сервера используется введённый адрес как есть.");
        ru("\"%s\" is not a valid server name.", "«%s» — недопустимое имя сервера.");
        ru("Room Name", "Название комнаты");
        ru("Leave empty for public room", "Пусто — общая комната");
        ru("Multiplayer room name. Leave empty for the main public world (default). Set a name to join a private room with friends.",
                "Название комнаты мультиплеера. Оставьте пустым для общего мира (по умолчанию). Укажите название, чтобы играть с друзьями в закрытой комнате.");
        ru("Clear (Public)", "Очистить (общая)");
        ru("Crew Name", "Название команды");
        ru("Crew name (e.g. DRIFT, SPEED)", "Название команды (например, DRIFT, SPEED)");
        ru("Friends who type the same crew name always see each other in free roam, however far apart, with names and map arrows in the crew's colour. Up to 4 crews. Anyone who types the name joins.",
                "Друзья с одинаковым названием команды всегда видят друг друга в свободной езде на любом расстоянии — с именами и стрелками на карте цвета команды. До 4 команд. Вступает любой, кто введёт название.");

        // GPU driver
        ru("System default driver", "Системный драйвер");
        ru("Import ZIP", "Импорт ZIP");
        ru("Delete Custom Drivers", "Удалить свои драйверы");
        ru("All custom drivers removed. Using system default driver.", "Все свои драйверы удалены. Используется системный драйвер.");
        ru("Driver Check", "Проверка драйвера");
        ru("Could not check driver: %s", "Не удалось проверить драйвер: %s");
        ru("Could not use driver: ", "Драйвер не работает: ");
        ru("error initializing graphics driver.", "ошибка инициализации графического драйвера.");
        ru("Test was closed or cancelled.", "Проверка закрыта или отменена.");
        ru("Driver test timed out after 20 seconds", "Проверка драйвера не уложилась в 20 секунд");
        ru("Vulkan is not supported on this device.", "Vulkan не поддерживается на этом устройстве.");
        ru("Graphics API:\n• Direct3D 9 via OpenGL ES (", "Графический API:\n• Direct3D 9 через OpenGL ES (");
        ru("Graphics API:\n• Direct3D 9 via Vulkan (", "Графический API:\n• Direct3D 9 через Vulkan (");
        ru("GPU Renderer:\n• ", "Графический процессор:\n• ");
        ru("Unknown GPU", "Неизвестный GPU");
        ru("Driver:\n• ", "Драйвер:\n• ");
        ru("Active Driver Profile:\n• ", "Активный профиль драйвера:\n• ");
        ru("Features & Compatibility:\n", "Возможности и совместимость:\n");
        ru("• BC Textures: ", "• BC-текстуры: ");
        ru("Hardware (GPU)", "аппаратно (GPU)");
        ru("CPU emulated", "эмуляция на CPU");
        ru("• Unsupported vertex types: ", "• Неподдерживаемые типы вершин: ");
        ru("• Status: ", "• Статус: ");
        ru("Compatible with NFSU2 Revived", "совместим с NFSU2 Revived");
        ru("Missing features: %s", "не хватает возможностей: %s");
        ru("Use system driver", "Использовать системный");
        ru("Play anyway", "Всё равно играть");
        ru("Invalid diagnostic: %s", "Некорректная диагностика: %s");
        ru("Importing Vulkan driver…", "Импорт драйвера Vulkan…");
        ru("Driver imported: %s. Use Check driver to verify.", "Драйвер импортирован: %s. Проверьте его кнопкой «Проверить драйвер».");
        ru("Could not import driver: %s", "Не удалось импортировать драйвер: %s");
        ru("Checking GPU & OpenGL ES driver…", "Проверка GPU и драйвера OpenGL ES…");
        ru("Checking GPU & Vulkan driver…", "Проверка GPU и драйвера Vulkan…");
        ru("Could not open driver ZIP URI.", "Не удалось открыть ZIP драйвера.");
        ru("Could not create driver directory.", "Не удалось создать папку драйвера.");
        ru("This driver requires a newer version of Android.", "Этому драйверу нужна более новая версия Android.");
        ru("No Vulkan driver library (.so) found in ZIP.", "В ZIP нет библиотеки драйвера Vulkan (.so).");
        ru("Could not install driver.", "Не удалось установить драйвер.");
        ru("ZIP contains too many files.", "В ZIP слишком много файлов.");
        ru("Driver package is too large.", "Пакет драйвера слишком большой.");
        ru("Driver must be an Android ARM64 (.so) library, not PC or 32-bit.", "Драйвер должен быть библиотекой Android ARM64 (.so), не для ПК и не 32-битной.");

        // Crashes and reports
        ru("Saving diagnostic ZIP…", "Сохранение ZIP диагностики…");
        ru("The game crashed", "Игра вылетела");
        ru("The game crashed unexpectedly", "Игра неожиданно вылетела");
        ru("The game stopped responding", "Игра перестала отвечать");
        ru(".\n\nDiagnostic ZIP saved to:\n• %s", ".\n\nZIP диагностики сохранён:\n• %s");
        ru(".\n\nCould not save the diagnostic ZIP: %s", ".\n\nНе удалось сохранить ZIP диагностики: %s");
        ru("Report on GitHub", "Сообщить на GitHub");
        ru("Preparing log…", "Подготовка лога…");
        ru("The diagnostic log has been saved to:\n%s\nand /sdcard/NFSU2/%s"
                        + "\n\nA GitHub issue will open on mininxd/NFSU2-Revived-Android with a pre-filled technical summary. Describe what happened and, "
                        + "if possible, attach that ZIP (GitHub does not allow attaching files automatically).",
                "Лог диагностики сохранён:\n%s\nи /sdcard/NFSU2/%s"
                        + "\n\nОткроется issue на GitHub в mininxd/NFSU2-Revived-Android с заполненной технической сводкой. Опишите, что произошло, "
                        + "и по возможности приложите этот ZIP (GitHub не позволяет прикрепить файл автоматически). Пишите на английском.");
        ru("Open GitHub", "Открыть GitHub");
        ru("Save ZIP Only", "Только сохранить ZIP");
        ru("Could not prepare log: %s", "Не удалось подготовить лог: %s");
        ru("Diagnostic ZIP successfully saved to:\n• %s", "ZIP диагностики сохранён:\n• %s");
        ru("\n\nYou can attach or send this file for troubleshooting.", "\n\nЭтот файл можно приложить или отправить для разбора проблемы.");
        ru("Diagnostic Saved", "Диагностика сохранена");
        ru("Save Diagnostic", "Сохранение диагностики");
        ru("Could not save diagnostic: %s", "Не удалось сохранить диагностику: %s");
        ru("Diagnostics & Bug Report", "Диагностика и отчёт об ошибке");
        ru("\n\nChoose an option below to report on GitHub or save the diagnostic ZIP file.",
                "\n\nВыберите ниже: сообщить на GitHub или сохранить ZIP диагностики.");
        ru("Generate diagnostic logs, crash traces, and system specs to report an issue or save locally.",
                "Собрать логи, трассировки вылетов и данные о системе, чтобы сообщить о проблеме или сохранить у себя.");
        ru("Save Diagnostic ZIP", "Сохранить ZIP");
        ru("No web browser found to open %s", "Нет браузера, чтобы открыть %s");

        // Game folder
        ru("Enter folder path or tap Browse to select from file manager:", "Введите путь к папке или нажмите «Обзор», чтобы выбрать её:");
        ru("Browse Folders…", "Обзор папок…");
        ru("Select Game Folder", "Папка игры");
        ru("Reset Default", "По умолчанию");
        ru("Custom Location", "Своя папка");
        ru("Could not resolve storage path from selected folder. Use Browse Folders or enter the path directly.",
                "Не удалось определить путь выбранной папки. Воспользуйтесь «Обзором папок» или введите путь вручную.");
        ru("SPEED2.EXE found in this folder", "В этой папке есть SPEED2.EXE");
        ru("Tap a folder to open it, or tap Use This Folder", "Нажмите на папку, чтобы открыть её, или «Выбрать эту папку»");
        ru("..  (Parent folder)", "..  (на уровень выше)");
        ru("Browse Game Folder", "Обзор папок");
        ru("Use This Folder", "Выбрать эту папку");
        ru("System Picker", "Системный выбор");
        ru("Folder Picker", "Выбор папки");
        ru("Could not launch folder picker: %s", "Не удалось открыть выбор папки: %s");

        // In game
        ru("NFSU2 Revived\nChecking %s…", "NFSU2 Revived\nПроверка %s…");
        ru("Allow file access to read the nfsu2 folder from internal storage", "Разрешите доступ к файлам, чтобы читать папку nfsu2 во внутренней памяти");
        ru("Session Interrupted", "Сессия прервана");
        ru("Android OS paused the graphics pipeline while the game was in the background.\n\nTap Quick Restart to reload cleanly in ~1 second.",
                "Android приостановил графику, пока игра была в фоне.\n\nНажмите «Быстрый перезапуск», чтобы перезагрузиться примерно за секунду.");
        ru("Quick Restart", "Быстрый перезапуск");
        ru("Try Resume", "Продолжить");
        ru("Exit to Launcher", "Выйти в лаунчер");
        ru("Are you sure you want to exit to the launcher?", "Точно выйти в лаунчер?");
        ru("Type in game", "Ввод текста в игру");
        ru("Type", "Ввести");
        ru("Name, email or password", "Имя, почта или пароль");
        ru("Replace current name", "Заменить текущее имя");
        ru("Up to 40 characters: letters, numbers and . , - _ @ + ! # $ % & * ( ) = ? / ; :",
                "До 40 символов: латинские буквы, цифры и . , - _ @ + ! # $ % & * ( ) = ? / ; :");
        ru("Tilt Steering", "Управление наклоном");
        ru("This device does not have an accelerometer", "На этом устройстве нет акселерометра");
        ru("Steer by tilting device", "Управлять наклоном устройства");
        ru("Invert steering direction", "Инвертировать направление");
        ru("Sensitivity: %s×", "Чувствительность: %s×");
        ru("Hold the device in your playing position when applying. Tilting steers left/right; pedals remain on screen.",
                "При применении держите устройство так, как играете. Поворачивайте наклоном влево-вправо, педали остаются на экране.");
        ru("Apply and calibrate", "Применить и откалибровать");

        // Touch controls
        ru("RESET", "СБРОС");
        ru("SAVE", "ГОТОВО");
        ru("CANCEL", "ОТМЕНА");
        ru("EXIT", "ВЫХОД");
        ru("SHOW BUTTON", "ПОКАЗАТЬ");
        ru("HIDE BUTTON", "СКРЫТЬ");
        ru("OPTIONS", "НАСТРОЙКИ");
        ru("OPACITY (%d%%)", "ПРОЗР. (%d%%)");
        ru("Touch buttons hidden. Tap Settings at top right to restore.", "Сенсорные кнопки скрыты. Вернуть — кнопка настроек справа сверху.");
        ru("Touch buttons visible.", "Сенсорные кнопки показаны.");
        ru("Touch Button Size", "Размер кнопок");
        ru("Auto (Responsive)", "Авто (по экрану)");
        ru("80% (Compact)", "80% (компактно)");
        ru("100% (Normal)", "100% (обычно)");
        ru("125% (Large)", "125% (крупно)");
        ru("150% (Extra Large)", "150% (очень крупно)");
        ru("175% (Huge)", "175% (огромные)");
        ru("200% (Max)", "200% (максимум)");
        ru("Touch Button Opacity", "Прозрачность кнопок");
        ru("Opacity: %d%%", "Непрозрачность: %d%%");
        ru("Reset (100%)", "Сбросить (100%)");
        ru("Control Options", "Настройки управления");
        ru("Touch Button Size (%s)", "Размер кнопок (%s)");
        ru("Touch Button Opacity (%d%%)", "Прозрачность кнопок (%d%%)");
        ru("Steering: Buttons / Thumb stick", "Управление: кнопки / стик");
        ru("Tilt steering", "Управление наклоном");
        ru("FPS limit", "Лимит FPS");
        ru("Show Touch Buttons", "Показать сенсорные кнопки");
        ru("Hide Touch Buttons", "Скрыть сенсорные кнопки");
        ru("Save layout preset", "Сохранить раскладку");
        ru("Load layout preset", "Загрузить раскладку");
        ru("Steering Mode", "Способ управления");
        ru("Buttons (◀ ▶ arrows)", "Кнопки (стрелки ◀ ▶)");
        ru("Thumb stick (Analog stick)", "Стик (аналоговый)");
        ru("Save driving layout", "Сохранить раскладку для езды");
        ru("Save menu layout", "Сохранить раскладку для меню");
        ru("Layout name", "Название раскладки");
        ru("Enter a name", "Введите название");
        ru("Layout saved: %s", "Раскладка сохранена: %s");
        ru("Could not save layout", "Не удалось сохранить раскладку");
        ru("No saved layouts for this mode yet", "Для этого режима ещё нет сохранённых раскладок");
        ru("Load layout", "Загрузить раскладку");
        ru("Could not load layout", "Не удалось загрузить раскладку");
    }
}
