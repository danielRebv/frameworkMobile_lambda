s
# 🚀 Mobile Automation Framework

![Java](https://img.shields.io/badge/Java-21-orange)
![Appium](https://img.shields.io/badge/Appium-2.x-blue)
![Cucumber](https://img.shields.io/badge/Cucumber-7.x-green)
![Gradle](https://img.shields.io/badge/Gradle-Build-success)
![Status](https://img.shields.io/badge/Tests-Passing-brightgreen)

Framework de automatización móvil diseñado para pruebas **end-to-end** en aplicaciones Android (preparado para iOS), con soporte para ejecución **local y cloud (LambdaTest)**, orientado a entornos **enterprise y CI/CD**.

---

## ✨ Características Principales

* 📱 Soporte **Android (iOS ready)**
* ☁️ Ejecución en **LambdaTest (cloud)**
* 💻 Ejecución **local con Appium**
* 🧪 BDD con **Cucumber + Gherkin**
* ⚙️ Ejecución dinámica vía **Gradle**
* 🧵 Preparado para **paralelismo**
* 🧩 Arquitectura desacoplada (Factory + POM + Hooks)
* 📊 Reportes con **ExtentReports + screenshots**
* 🏷️ Soporte de **tags dinámicos**
* 🔁 Escalable para CI/CD

---

## 🧱 Stack Tecnológico

| Tecnología    | Uso                   |
| ------------- | --------------------- |
| Java 21       | Lenguaje principal    |
| Appium        | Automatización mobile |
| Selenium 4    | Base WebDriver        |
| Cucumber      | BDD                   |
| JUnit 5       | Runner                |
| Gradle        | Build & ejecución     |
| ExtentReports | Reporting             |

---

## 📂 Estructura del Proyecto

```bash
src/test/java
│
├── config              # Configuración dinámica (ExecutionConfig, enums)
├── driver              # DriverManager + MobileDriverFactory
├── hooks               # Before / After (lifecycle)
├── pages               # Page Objects (Android / iOS ready)
├── runners             # TestRunner (JUnit Platform)
├── stepsdefinitions    # Step Definitions (Cucumber)
└── utils               # Reporting + helpers
```

---

## ⚙️ Configuración

### 🔹 execution.properties

```properties
execution=LOCAL
platform=Android
deviceName=Pixel
automationName=UiAutomator2
app=C:\\Users\\Daniel\\Desktop\\demoapp.apk
```

---

## ▶️ Ejecución

### 🟢 Local

```bash
gradle testMobile -Dexecution=LOCAL -Dplatform=Android
gradle testMobile -Dplatform=Android -Dexecution=LOCAL -Dtags="@smoke"
```

---

### ☁️ Remoto (LambdaTest)

```bash
gradle testMobile -Dexecution=REMOTE -Dplatform=Android
gradle testMobile -Dplatform=Android -Dexecution=REMOTE -Dtags="@smoke"
```

---

### 🎯 Filtrar por Tags

```bash
gradle testMobile -Dtags="@smoke"
gradle testMobile -Dplatform=Android -Dexecution=REMOTE -Dtags="@smoke"
gradle testMobile -Dexecution=REMOTE -Dtags="@regression"
```
---

### 🔥 Paralelismo

```bash
gradle testMobile -Dparallel=true -Dthreads=3
gradle testMobile -Dplatform=Android -Dexecution=REMOTE -Dparallel=true -Dthreads=3
```

---

## 🧠 Arquitectura

El framework implementa:

* 🔹 **Factory Pattern** → creación de drivers (local/remote)
* 🔹 **Page Object Model (POM)**
* 🔹 **ThreadLocal** → soporte para paralelismo
* 🔹 **ExecutionConfig dinámico** → control desde Gradle
* 🔹 **Hooks desacoplados** → lifecycle limpio

---

## 📊 Reporting

* 📸 Screenshots automáticos por step
* 📁 Reporte HTML con ExtentReports
* ☁️ Integración con LambdaTest:

    * Estado (`passed / failed`)
    * Tags dinámicos
    * Build dinámico

---

## ☁️ LambdaTest

* Ejecución en dispositivos reales/emulados
* Integración directa con capabilities
* Control dinámico desde Gradle
* Compatible con paralelismo

---

## 🔄 CI/CD (Ready)

Ejemplo básico con GitHub Actions:

```yaml
name: Mobile Tests

on: [push]

jobs:
  test:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout
        uses: actions/checkout@v3

      - name: Setup Java
        uses: actions/setup-java@v3
        with:
          distribution: 'temurin'
          java-version: '21'

      - name: Run Tests
        run: gradle testMobile -Dexecution=REMOTE -Dtags="@smoke"
```

---

## 🛣️ Roadmap

* [ ] Soporte completo iOS (XCUITest)
* [ ] Multi-device paralelo
* [ ] Data-driven testing
* [ ] Retry automático
* [ ] Integración con Test Management (Azure / Jira)

---

## 🧑‍💻 Autor

Framework desarrollado por  **Daniel Rebolledo SDET**



---

## 📌 Notas

* ⚠️ No modificar código para cambiar entorno → usar Gradle
* ⚠️ Compatible con ejecución local y cloud
* ⚠️ Preparado para equipos y CI/CD


