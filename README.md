# VB Bank - Simplified Automation Framework (No-surprises)

## Goals
- **Teammate-friendly**: intent is written next to the action.
- **One wait class**: `SmartWaits` handles waits + healing.
- **Safe healing**: if AI fails/missing key, tests fail normally (no framework crash).

## Configure Gemini
Edit: `src/test/resources/config.properties`
- `healing.enabled=true`
- `gemini.api.key=YOUR_KEY`

## Run TestNG (28 tests)
- IntelliJ: run `testng.xml`
- Maven: `mvn clean test`

## Run Cucumber (28 scenarios)
- IntelliJ: run `src/test/java/com/vbbank/cucumber/RunCucumberTest.java`
- Maven: `mvn clean test -Pcucumber`

## Cucumber report
After run:
- `target/cucumber-reports/cucumber.html`
- `target/cucumber-reports/cucumber.json`
"# study" 
"# studymainproject" 
