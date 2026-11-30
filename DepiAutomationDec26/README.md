# DepiAutomationDec26

Selenium + Java + TestNG automation for the **SauceDemo checkout** flow.

## Design
- **POM** — one class per page in `src/main/java`, all extending `BasePage`.
- **OOP** — inheritance (`BasePage`/`BaseTest`), encapsulation (private locators, public actions), abstraction (wait helpers hidden in `BasePage`).
- **Data-driven** — no hardcoded data in tests: customers/products/messages live in `src/test/resources/testdata/checkoutData.json`, env settings in `config.properties`, fed by TestNG `@DataProvider`.
- **Explicit waits** only (`WebDriverWait` + `ExpectedConditions`), no implicit waits or `Thread.sleep`.
- **Allure** — `@Epic/@Feature/@Story/@Severity`, `@Step` on page actions, screenshot attached on every test end.

## Run
```
mvn clean test
mvn allure:serve        # opens the report
```
Override config at runtime: `mvn test -Dbrowser=edge -Dheadless=true`
