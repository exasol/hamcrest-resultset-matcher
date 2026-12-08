# Matcher for SQL Result Sets 1.7.6, released 2026-12-08

Code name: Java 17 Compatibility

## Summary

This release restores Java 17 compatibility after the previous release was built with Java 21. It also replaces Apache Derby with H2 for integration tests.

## Dependency Updates

### Test Dependency Updates

* Updated `com.exasol:exasol-testcontainers:8.0.2` to `9.0.1`
* Added `com.h2database:h2:2.5.252`
* Removed `org.apache.derby:derby:10.17.1.0`
* Removed `org.junit.jupiter:junit-jupiter-engine:5.14.4`
* Removed `org.junit.jupiter:junit-jupiter-params:5.14.4`
* Added `org.junit.jupiter:junit-jupiter:6.1.3`
