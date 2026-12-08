# QA Bootcamp Week 4: Java

A Maven project containing a profile validator, its unit tests, and Toolshop API tests.

## Project files

- `src/main/java/.../validator`: user settings, user profile, and validation logic.
- `src/test/java/.../validator`: 9 JUnit tests for `isNotified` and `notificationLabel`.
- `src/test/java/.../api`: 3 REST Assured tests for the Toolshop API.
- `pom.xml`: Java version, dependencies, and build configuration.

The validator tests cover notifications on/off, missing settings or notification values, and a missing user.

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

Use `./mvnw` instead of `.\mvnw.cmd` on macOS or Linux. The project targets JDK 25 LTS.
