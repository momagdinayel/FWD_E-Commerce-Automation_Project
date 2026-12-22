# FWD E-Commerce Automation Project

[![Build and dry run](https://github.com/momagdinayel/FWD_E-Commerce-Automation_Project/actions/workflows/tests.yml/badge.svg)](https://github.com/momagdinayel/FWD_E-Commerce-Automation_Project/actions/workflows/tests.yml)
![Java](https://img.shields.io/badge/Java-21-007396?logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.55-43B02A?logo=selenium&logoColor=white)
![Cucumber](https://img.shields.io/badge/Cucumber-8.1-23D96C?logo=cucumber&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.13-FF7F00)

A BDD UI test suite for the [nopCommerce demo store](https://demo.nopcommerce.com/), built as the final project of the Udacity Front-End/Web Development (FWD) automation-testing nanodegree. It uses Selenium WebDriver with Java, the Page Object Model and Cucumber, and covers the store's main customer features. Maven produces a detailed HTML report after every run.

> **Status:** the nopCommerce demo is now behind a Cloudflare bot challenge that blocks automated browsers, so the live scenarios cannot run today (see [Notes](#notes)). CI therefore compiles the project and runs a Cucumber dry run that checks every step has a definition.

## What it covers

| # | Feature | Scenarios | Checks |
|---|---------|-----------|--------|
| 1 | Register | 1 | Fills the form with valid data; success message, URL, account/logout links and message colour |
| 2 | Login | 2 | Valid login shows the account links; invalid login shows the error message |
| 3 | Forgot password | 1 | Recovery e-mail confirmation message |
| 4 | Search | 2 outlines (7 examples) | Product list for a keyword, and exact product lookup by SKU |
| 5 | Switch currencies | 1 | Euro then US Dollar; every price shows the right symbol |
| 6 | Categories | 1 | Computers > Software, Books, Electronics > Cell phones, Gift Cards |
| 7 | Filter with colour | 1 | Apparel > Shoes, then the Red attribute filter |
| 8 | Tags | 1 | "cool", "game" and "computer" popular tags |
| 9 | Cart | 1 | Adds two phones and a physical gift card; success notification |
| 10 | Wishlist | 1 | Adds three products to the wishlist; success notification |
| 11 | Slider | 1 | Home page slider links open the right product pages |
| 12 | Follow us | 4 | Facebook, Twitter, RSS and YouTube links open the right URL |

That is 22 scenarios (counting each example row). The features are in [`src/main/resources/features`](src/main/resources/features).

## Tech stack

- **Selenium 4.55** with the built-in **Selenium Manager** (no driver binaries, no WebDriverManager)
- **Cucumber 8.1** (Gherkin) run through **TestNG** (`AbstractTestNGCucumberTests`)
- **Page Object Model**: `P01_RegisterPage` ... `P12_FollowUsPage`
- **Explicit waits** (`WebDriverWait` + `ExpectedConditions`) in place of fixed sleeps
- **masterthought cucumber-reporting** for the HTML report, plus Cucumber's built-in HTML, JSON and JUnit outputs
- **Maven** (Surefire 3.7), **GitHub Actions** CI

## Project structure

```
src
├── main/resources/features/          # Gherkin feature files F01 ... F12
└── test/java/org/example
    ├── Pages/                        # Page objects P01 ... P12
    ├── Runner/Runner.java            # Cucumber + TestNG runner, report plugins, @Runner tag
    └── StepDefinition/               # Step definitions D01 ... D12 and Hooks (browser lifecycle, waits)
docs/screenshots/                     # 2022 screenshots: IDE setup and the original report
.github/workflows/tests.yml           # CI: compile + Cucumber dry run
```

## Run it

You need JDK 21+, Maven 3.9+ and Google Chrome.

```bash
# the full suite in a visible Chrome window
mvn clean verify

# headless
mvn clean verify -Dheadless=true

# compile only, and a dry run that checks every step has a definition (what CI runs)
mvn -B -q -DskipTests test-compile
mvn -B test -Dcucumber.execution.dry-run=true
```

Surefire runs with `testFailureIgnore=true`, so the report is always generated. The `maven-cucumber-reporting` goal on `verify` still fails the build when a scenario fails.

## Reports

| Report | Location |
|--------|----------|
| masterthought Cucumber HTML | `target/cucumberReports/reports/cucumber-html-reports/overview-features.html` |
| Cucumber built-in HTML | `target/cucumberReports/cucumber-pretty.html` |
| Cucumber JSON / JUnit XML | `target/cucumberReports/cucumber-TestReport.json`, `target/cucumberReports/cukes.xml` |
| TestNG / Surefire | `target/surefire-reports/` |

CI uploads these as the **test-reports** artifact of each run. A screenshot of the original 2022 report is in [`docs/screenshots`](docs/screenshots).

## Notes

- **Blocked target site.** `https://demo.nopcommerce.com/` now answers with a Cloudflare "Just a moment..." challenge (HTTP 403 to plain requests). Real Chrome, headed or headless, started by Selenium does not get past it, so on 2026-12-22 all 22 scenarios stopped at the first page with `NoSuchElementException`. The tests and assertions are unchanged. They will run again if the site lets automation through, or if the suite is pointed at a self-hosted nopCommerce.
- **What CI does instead.** It compiles the project and runs the Cucumber dry run, which fails on any undefined or misnamed step.
- **Shared demo data.** The demo store is public and resets, so a scenario that needs the registered test account can fail if the account no longer exists. The account details are in the feature files.
- **Slider scenario.** It keeps a short fixed pause after the slider buttons, because the slide change is an animation with nothing in the DOM to wait on.
- The product element IDs used by the cart, wishlist and colour-filter pages come from the demo's seed data and may change.

## Changelog

- **2026-12**: modernized to Java 21, Selenium 4.55, Cucumber 8.1 and TestNG 7.13. WebDriverManager and the obsolete `selenium-devtools-v102` dependency were removed in favour of Selenium Manager. Added `-Dheadless=true`. Fixed sleeps were replaced with explicit waits. Added GitHub Actions CI (compile + dry run), a `.gitignore`, and stopped committing `target/`, `.idea/`, driver binaries and generated reports. Documented the Cloudflare block.
- **2022-06**: first version (Udacity FWD project submission).
