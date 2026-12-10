# QA Bootcamp Week 4: Java

A Maven project containing a profile validator, its unit tests, and Toolshop API tests.

## Project files

- `src/main/java/.../validator`: user settings, user profile, and validation logic.
- `src/test/java/.../validator`: 9 JUnit tests for `isNotified` and `notificationLabel`.
- `src/test/java/.../api/ToolshopApiTest.java`: 3 REST Assured tests for product, cart, and cart cleanup behavior.
- `src/test/java/.../api/LegacyToolshopApiTest.java`: REST Assured tests for product listing, product details, product count, brands, and categories.
- `pom.xml`: Java version, dependencies, and build configuration.

The validator tests cover notifications on/off, missing settings or notification values, and a missing user.
The API test work today added coverage for Toolshop product and cart endpoints, plus a legacy API test suite for product and category checks.

## Run tests

Run all tests:

```powershell
.\mvnw.cmd test
```

Run only the profile validator tests:

```powershell
.\mvnw.cmd test -Dtest=ProfileValidatorTest
```

Run only the Toolshop API tests:

```powershell
.\mvnw.cmd test -Dtest=ToolshopApiTest
```

Run only the legacy Toolshop API tests:

```powershell
.\mvnw.cmd test -Dtest=LegacyToolshopApiTest
```

Use `./mvnw` instead of `.\mvnw.cmd` on macOS or Linux. The project targets JDK 25 LTS.
