# Matcher for SQL Result Sets 1.7.6, released 2026-12-02

Code name: Java 17 Compatibility

## Summary

This release restores Java 17 compatibility after the previous release was built with Java 21. It also replaces Apache Derby with H2 for integration tests.

## Dependency Updates

### Test Dependency Updates

* Added `com.h2database:h2:2.4.240`
* Removed `org.apache.derby:derby:10.17.1.0`
