# System Requirements

## Introduction

Hamcrest ResultSet Matcher supports integration tests that compare JDBC result sets with another result set or with an expected table expressed in Java.

## Goals

* Make JDBC result-set assertions declarative and diagnostic.
* Support exact and configurable cell matching.

## Evidence Base

This draft was reverse-engineered from:

* `README.md` and `doc/user_guide/user_guide.md`
* `doc/developer_guide/developer_guide.md`
* Integration and unit tests in `src/test/java/`
* Public matchers in `src/main/java/com/exasol/matcher/`

## Terms and Abbreviations

###### JDBC Result Set

A `java.sql.ResultSet` returned by a JDBC query.

###### Expected Table

A table definition built with `ResultSetStructureMatcher.table()`.

## User Roles

###### Java Test Author

A developer who writes tests for database-backed Java code.

## Features

### Compare JDBC Result Sets
`feat~compare-result-sets~1`

The library compares two JDBC result sets in a Hamcrest assertion.

Needs: req

### Match Result Sets Against Java Tables
`feat~match-java-tables~1`

The library matches a JDBC result set against an expected table defined in Java.

Needs: req

## User Requirements

### Compare Result-Set Structure and Values
`req~compare-result-set-content~1`

`ResultSetMatcher` compares column count, JDBC column types, row count, and cell values of two result sets in row order, and reports the first mismatch.

Covers:
- `feat~compare-result-sets~1`

Needs: scn

### Define Expected Rows
`req~define-expected-table~1`

`ResultSetStructureMatcher` lets a test author define expected rows and optionally expected JDBC column type names.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Match Expected Rows in Order
`req~match-expected-rows-in-order~1`

The table matcher matches expected rows in definition order, including their cell values and, when specified, column type names.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Match Expected Rows in Any Order
`req~match-expected-rows-in-any-order~1`

The table matcher matches every expected row exactly once without requiring row order and reports ambiguous row matches.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Match Cells With Exact Java Types
`req~match-cells-with-exact-java-types~1`

The table matcher matches a cell only when its value and Java type equal the expected value and type in strict mode.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Match Cells Without Java Type Checks
`req~match-cells-without-java-type-checks~1`

The table matcher matches compatible cell values without comparing their Java types in no-Java-type-check mode.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Match Cells With Safe Upcasts
`req~match-cells-with-safe-upcasts~1`

The table matcher matches a numeric cell when its Java type safely upcasts to the expected Java type in upcast-only mode.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Match Cells With Custom Value Matchers
`req~match-cells-with-custom-value-matchers~1`

The table matcher accepts nested Hamcrest matchers and numeric tolerances for expected cells.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Decode Date and Timestamp Values With a Calendar
`req~decode-temporal-values-with-calendar~1`

The table matcher accepts a caller-provided calendar or a UTC calendar for JDBC `DATE` and `TIMESTAMP` values.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Decode Temporal Values Without a Configured Calendar
`req~decode-temporal-values-without-configured-calendar~1`

The table matcher reads JDBC `DATE` and `TIMESTAMP` values with the JDBC driver's default calendar when no calendar is configured.

Covers:
- `feat~match-java-tables~1`

Needs: scn

### Render Temporal Mismatches in UTC
`req~render-temporal-mismatches-in-utc~1`

The table matcher renders JDBC date and timestamp values in UTC in mismatch descriptions.

Covers:
- `feat~match-java-tables~1`

Needs: scn

## Acceptance Scenarios

### Equal Result Sets Match
`scn~equal-result-sets-match~1`

**Given** two result sets with equal structure and values
**When** a test author applies `matchesResultSet`
**Then** the assertion matches

Covers:
- `req~compare-result-set-content~1`

Needs: dsn

### Expected Table Matches Ordered Results
`scn~expected-table-matches-ordered-results~1`

**Given** a result set
**And** an expected table with equal ordered rows
**When** a test author applies `matches()`
**Then** the assertion matches

Covers:
- `req~define-expected-table~1`
- `req~match-expected-rows-in-order~1`

Needs: dsn

### Ordered Mismatch Reports a Deviation
`scn~ordered-mismatch-reports-deviation~1`

**Given** an expected table with a different row, cell, or specified column type
**When** a test author applies `matches()`
**Then** the mismatch description identifies the deviation

Covers:
- `req~match-expected-rows-in-order~1`

Needs: dsn

### Unordered Rows Match Exactly Once
`scn~unordered-rows-match-exactly-once~1`

**Given** result rows in a different order from an expected table
**When** a test author applies `matchesInAnyOrder()`
**Then** the assertion matches when every expected row has exactly one result-row match

Covers:
- `req~match-expected-rows-in-any-order~1`

Needs: dsn

### Strict Cell Matching Matches Equal Types
`scn~strict-cell-matching-matches-equal-types~1`

**Given** an expected cell value
**And** a result-set cell with the same value and Java type
**When** a test author applies strict matching
**Then** the assertion matches

Covers:
- `req~match-cells-with-exact-java-types~1`

Needs: dsn

### Type-Independent Cell Matching Matches Compatible Values
`scn~type-independent-cell-matching-matches-compatible-values~1`

**Given** an expected cell value
**And** a compatible result-set value with a different Java type
**When** a test author applies no-Java-type-check matching
**Then** the assertion matches

Covers:
- `req~match-cells-without-java-type-checks~1`

Needs: dsn

### Upcast-Only Cell Matching Matches Safe Upcasts
`scn~upcast-only-cell-matching-matches-safe-upcasts~1`

**Given** an expected numeric cell value
**And** a result-set value with a safely upcastable Java type
**When** a test author applies upcast-only matching
**Then** the assertion matches

Covers:
- `req~match-cells-with-safe-upcasts~1`

Needs: dsn

### Custom Value Matchers Match Cells
`scn~custom-value-matchers-match-cells~1`

**Given** an expected cell with a nested Hamcrest matcher or numeric tolerance
**When** a result-set cell satisfies the expected matcher
**Then** the assertion matches

Covers:
- `req~match-cells-with-custom-value-matchers~1`

Needs: dsn

### Calendar Decodes Temporal Values
`scn~calendar-decodes-temporal-values~1`

**Given** a result set with a JDBC date or timestamp
**And** a configured calendar
**When** the table matcher reads the cell
**Then** the matcher uses the configured calendar

Covers:
- `req~decode-temporal-values-with-calendar~1`

Needs: dsn

### Default Calendar Decodes Temporal Values
`scn~default-calendar-decodes-temporal-values~1`

**Given** a result set with a JDBC date or timestamp
**And** no configured calendar
**When** the table matcher reads the cell
**Then** the matcher uses the JDBC driver's default calendar

Covers:
- `req~decode-temporal-values-without-configured-calendar~1`

Needs: dsn

### Temporal Mismatch Values Use UTC
`scn~temporal-mismatch-values-use-utc~1`

**Given** a temporal cell value differs from the expected value
**When** Hamcrest renders the mismatch description
**Then** the temporal values use UTC notation

Covers:
- `req~render-temporal-mismatches-in-utc~1`

Needs: dsn
