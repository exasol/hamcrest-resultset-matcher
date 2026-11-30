# Architecture Constraints

## Technical Constraints

### Java 11 Library Compatibility
`constr~java-11-library-compatibility~1`

The published library uses Java 11 bytecode and Java 11 APIs.

Status: draft

Needs: dsn

### Java 11-Compatible Build
`dsn~java-11-compatible-build~1`

The Maven compiler and Javadoc plugins use release 11 while the primary build runs on Java 21.

Status: draft

Covers:
- constr~java-11-library-compatibility~1

Needs: impl, bld, utest
