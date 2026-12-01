# Context and Scope

## System Boundary

The library contains Hamcrest matchers for JDBC `ResultSet` objects. JDBC drivers, test frameworks, databases, and the code under test are outside the library.

## Users and Neighboring Systems

* Java test authors use the public matcher classes through Hamcrest assertions.
* JDBC drivers provide result-set metadata and values.
* Maven packages the library for test dependencies.

## External Interfaces

The public Java API consists of `ResultSetMatcher`, `ResultSetStructureMatcher`, `CellMatcherFactory`, `FuzzyCellMatcher`, `UpcastOnlyCellMatcher`, and `TypeMatchMode`.

## State and Persistence

The library keeps matcher state only while evaluating an assertion. It has no persistent storage or network interface.

## Explicit Non-Goals

* The library does not execute SQL.
* The library does not manage database connections or result-set lifecycles.
