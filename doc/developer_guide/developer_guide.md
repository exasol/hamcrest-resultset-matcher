# Developer Guide

## Building with Java 17

The build requires JDK 17 and produces Java 17-compatible artifacts. Maven selects the JDK through the `java.version` property in `pom.xml` and the Maven Toolchains configuration.

Run the complete build, including integration tests, with:

```shell
mvn clean verify
```

The `test` goal runs Maven Surefire only; use `verify` to include the Maven Failsafe integration tests.
