# UI Automation Tests — Wikipedia

## Описание проекта

Учебный проект по дисциплине «Тестирование сервисов и приложений»,
направленный на автоматизацию тестирования пользовательских интерфейсов
веб-сайта Wikipedia и мобильного Android-приложения Wikipedia.

## Стек технологий

- Java 17
- Apache Maven 3.9.11
- Selenium WebDriver 4.42.0
- TestNG 7.11.0
- Appium Java Client 10.1.1
- Appium Server 3.9.1
- UiAutomator2 6.0.0
- Android SDK и ADB
- Google Chrome
- Page Object Model

Зависимости Java подключаются автоматически через Maven.

## Структура проекта

```text
ui-automation-tests/
├── src/test/java/org/example/
│   ├── core/
│   │   ├── BaseWebTest.java
│   │   └── BaseMobileTest.java
│   ├── pages/
│   │   ├── web/
│   │   │   ├── WikipediaHomePage.java
│   │   │   ├── EnglishWikipediaPage.java
│   │   │   ├── WikipediaArticlePage.java
│   │   │   └── WikipediaSearchResultsPage.java
│   │   └── mobile/
│   │       ├── WikipediaMobileHomePage.java
│   │       ├── WikipediaMobileSearchPage.java
│   │       └── WikipediaMobileArticlePage.java
│   └── tests/
│       ├── web/
│       │   └── WikipediaHomeTest.java
│       └── mobile/
│           └── WikipediaMobileTest.java
├── .gitignore
├── pom.xml
└── README.md
```

## Реализованные тестовые сценарии

### Веб-тестирование

Объект тестирования: https://www.wikipedia.org/

| № | Сценарий |
|---|---|
| 1 | Проверка отображения главной страницы |
| 2 | Переход на англоязычную версию Wikipedia |
| 3 | Поиск статьи Java |
| 4 | Поиск статьи Python |
| 5 | Проверка отображения результатов поиска |
| 6 | Навигация между связанными статьями |

Поиск статей параметризован с помощью TestNG DataProvider.

### Мобильное тестирование

Объект тестирования: Android-приложение Wikipedia.

| № | Сценарий |
|---|---|
| 1 | Проверка отображения главного экрана |
| 2 | Проверка результатов поиска |
| 3 | Открытие статьи и проверка её заголовка |
| 4 | Открытие оглавления и проверка раздела History |

## Подготовка окружения

Для запуска проекта необходимы:

- JDK 17;
- Apache Maven;
- Google Chrome;
- подключение к интернету;
- Node.js и npm для мобильного тестирования;
- Android SDK;
- Android-эмулятор или совместимое Android-устройство;
- Appium Server с драйвером UiAutomator2.

Необходимо настроить переменные окружения JAVA_HOME и ANDROID_HOME.

Проверка Java и Maven:

```powershell
java -version
mvn -version
```

## Запуск веб-тестов

Открыть терминал в корневой директории проекта и выполнить:

```powershell
mvn "-Dtest=WikipediaHomeTest" test
```

По умолчанию браузер запускается в режиме headless.
ChromeDriver подбирается автоматически с помощью Selenium Manager.

Для запуска с отображением окна браузера:

```powershell
mvn "-Dtest=WikipediaHomeTest" "-Dheadless=false" test
```

## Подготовка мобильного окружения

### 1. Установка Android SDK

Скачать Android Studio либо отдельно Android SDK Command-line Tools
с официального сайта:

https://developer.android.com/studio

Необходимые компоненты SDK:

- Android Platform Tools;
- Android Emulator;
- Android SDK Platform 30;
- Android SDK Build Tools 35.0.0;
- системный образ Android 11 (API 30), Google APIs, x86_64.

Для Android CLI компоненты можно установить командами:

```powershell
$android = "$env:ANDROID_HOME\cmdline-tools\latest\bin\android.exe"

& $android sdk install platform-tools emulator platforms/android-30 build-tools/35.0.0 system-images/android-30/google_apis/x86_64
```

При неполной установке эмулятора доступен официальный архив:

https://developer.android.com/studio/emulator_archive

### 2. Создание виртуального устройства

```powershell
& "$env:ANDROID_HOME\cmdline-tools\latest\bin\avdmanager.bat" create avd -n WikipediaTest -k "system-images;android-30;google_apis;x86_64" -d pixel_2
```

### 3. Запуск эмулятора

```powershell
& "$env:ANDROID_HOME\emulator\emulator.exe" -avd WikipediaTest -memory 1536 -cores 2 -no-window -no-audio -no-snapshot -no-boot-anim
```

Для запуска с графическим окном необходимо убрать параметр `-no-window`.

Проверка подключения и завершения загрузки:

```powershell
$adb = "$env:ANDROID_HOME\platform-tools\adb.exe"

& $adb devices
& $adb shell getprop sys.boot_completed
```

Ожидаемый результат последней команды — `1`.

### 4. Установка приложения Wikipedia

Загрузить APK из официального репозитория Wikimedia.

Версия, использованная при тестировании:

https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-50626-r-2026-12-16.apk

Установка приложения:

```powershell
& $adb install -r "$env:USERPROFILE\Downloads\wikipedia-50626-r-2026-12-16.apk"
```

Перед первым запуском тестов необходимо открыть приложение,
пройти приветственные экраны, оставить английский язык основным
и пропустить выбор персональных интересов.

В тестах используется параметр noReset=true, сохраняющий первоначальную
настройку приложения между тестовыми сессиями.

### 5. Установка Appium Server

```powershell
npm install -g appium@3.9.1
appium.cmd driver install uiautomator2@6.0.0
appium.cmd driver doctor uiautomator2
```

### 6. Запуск Appium Server

```powershell
appium.cmd --address 127.0.0.1 --port 4723
```

Appium Server и Android-эмулятор должны оставаться запущенными
на протяжении выполнения мобильных тестов.

## Запуск мобильных тестов

В отдельном терминале, в корневой директории проекта:

```powershell
mvn "-Dtest=WikipediaMobileTest" test
```

Параметры подключения по умолчанию:

- Appium URL: http://127.0.0.1:4723
- Automation Name: UiAutomator2
- Device UDID: emulator-5554
- App Package: org.wikipedia
- App Activity: .main.MainActivity

При необходимости параметры подключения можно переопределить:

```powershell
mvn "-Dtest=WikipediaMobileTest" "-Dandroid.udid=emulator-5554" "-Dappium.url=http://127.0.0.1:4723" test
```

## Особенности реализации

- Разделение тестов и Page Object классов.
- Централизованная инициализация и завершение работы драйверов.
- Использование явных ожиданий WebDriverWait.
- Использование TestNG-аннотаций и DataProvider.
- Проверка ожидаемых результатов с помощью Assert.
- Использование локаторов ID, CSS Selector, XPath,
  Accessibility ID и Android UIAutomator.
- Минимизация дублирования тестового кода.
- Отсутствие фиксированных задержек Thread.sleep.

## Результаты тестирования

Окружение:

- Windows 11;
- JDK 17;
- Google Chrome;
- Android 11, API 30;
- Android Emulator 37.3.10;
- Appium Server 3.9.1;
- UiAutomator2 6.0.0.

| Набор тестов | Всего | Успешно | Ошибки | Пропущено |
|---|---:|---:|---:|---:|
| Веб-тесты | 6 | 6 | 0 | 0 |
| Мобильные тесты | 4 | 4 | 0 | 0 |
| Итого | 10 | 10 | 0 | 0 |

Оба набора тестов успешно выполнены отдельными запусками Maven
с результатом BUILD SUCCESS.

Раздельный запуск позволяет снизить нагрузку на компьютер.
Тесты зависят от доступности внешнего сервиса Wikipedia
и актуальности его пользовательского интерфейса.

## Отчёты

Отчёты о результатах тестирования формируются Maven Surefire
в директории:

```text
target/surefire-reports/
```

## Заключение

В рамках проекта реализовано автоматизированное тестирование
веб-сайта и мобильного приложения Wikipedia.

Разработано 10 автотестов. Все тесты успешно прошли итоговую проверку.
Архитектура проекта позволяет расширять набор тестовых сценариев
и поддерживать существующие тесты при изменении интерфейса.