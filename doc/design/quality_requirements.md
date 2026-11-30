# Quality Requirements

## Code Quality

The Maven compiler enables lint warnings as errors and compiles production code for Java 11.

## Test Quality

JUnit 5 integration tests run against Apache Derby and Exasol test containers. Unit tests cover cell-matcher behavior.

## Static Analysis and Security Gates

GitHub Actions runs Maven verification, Project Keeper checks, dependency checks, and Sonar analysis when credentials are available.

## Testability and Coverage

Matcher behavior is observable through Hamcrest match results and mismatch descriptions. The CI build runs unit tests with Java 11 and the full verification build with Java 21.
