# Windows 11 + Java 25 Setup

This project is configured to compile with Java 25.

## Required local setup

1. Install JDK 25.0.4.1 on Windows 11.
2. In IntelliJ IDEA, open **File > Project Structure > Project**.
3. Set **Project SDK** to your installed JDK 25.0.4.1.
4. Set **Language level** to **25**.
5. In **Settings > Build, Execution, Deployment > Build Tools > Maven > Runner**, set the JRE to JDK 25.0.4.1.
6. Reload the Maven project.

## Verify Java from Windows Terminal / Command Prompt

```bat
java -version
javac -version
mvn -version
```

`java -version` should show your JDK 25.0.4.1 installation, and Maven should report Java 25.

## Browser driver

No hard-coded ChromeDriver or EdgeDriver path is used. Selenium Manager resolves the appropriate driver automatically on Windows.

The browser is selected in:

`src/test/resources/config.properties`

Default:

```properties
browser=chrome
```

Change it to `edge` if desired.

## Run tests

```bat
mvn clean test
```

## Generate Allure report

```bat
allure generate allure-results --clean -o allure-report
allure open allure-report
```
