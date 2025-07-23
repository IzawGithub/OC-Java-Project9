# Utils

This module create different class that either do not exist as dependencies, or
are outdated for the need of MediLabo.
This also set up common dependencies which are shared between all other modules.
Therefore, `utils` act as a root to all others.

Additionally, it also set up common code for tests, using [testFixtures](https://docs.gradle.org/current/userguide/java_testing.html#sec:java_test_fixtures),
and keep things [DRY](https://en.wikipedia.org/wiki/Don%27t_repeat_yourself).

## Testing

### Coverage

![Coverage](./assets/Coverage.png)

### Report

![Report](./assets/Report.png)
