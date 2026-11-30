# Runtime View

## Result-Set Comparison

### Compare Equal Result Sets
`dsn~compare-equal-result-sets~1`

**Given** an actual result set
**And** an expected result set
**When** `ResultSetMatcher` evaluates the assertion
**Then** it compares column count, JDBC type, row count, and supported cell values in row order
**And** records the first mismatch

Covers:
- scn~equal-result-sets-match~1

Needs: impl, itest

## Expected-Table Matching

### Build and Match Ordered Expected Rows
`dsn~build-and-match-ordered-rows~1`

**Given** a builder with expected rows and optional column types
**When** `matches()` creates and evaluates a structure matcher
**Then** the matcher validates metadata and each expected row in definition order

Covers:
- scn~expected-table-matches-ordered-results~1

Needs: impl, itest

### Describe an Ordered Deviation
`dsn~describe-ordered-deviation~1`

**Given** ordered row or metadata matching finds a difference
**When** Hamcrest requests the mismatch description
**Then** the matcher reports the row, column, expected value, and actual value when available

Covers:
- scn~ordered-mismatch-reports-deviation~1

Needs: impl, itest

### Match Unordered Rows Exactly Once
`dsn~match-unordered-rows-exactly-once~1`

**Given** unordered matching is selected
**When** the matcher reads each result row
**Then** it counts matches for every expected row
**And** rejects unmatched or ambiguous rows

Covers:
- scn~unordered-rows-match-exactly-once~1

Needs: impl, itest

## Cell Matching

### Match Strict Cell Types
`dsn~match-strict-cell-types~1`

**Given** strict matching is selected
**When** the factory creates a matcher for a non-matcher expected value
**Then** it combines an exact Java-type check with value matching

Covers:
- scn~strict-cell-matching-matches-equal-types~1

Needs: impl, itest

### Match Values Without Java Type Checks
`dsn~match-values-without-java-type-checks~1`

**Given** no-Java-type-check matching is selected
**When** the factory creates a matcher for an expected value
**Then** it uses fuzzy value matching without an additional Java-type matcher

Covers:
- scn~type-independent-cell-matching-matches-compatible-values~1

Needs: impl, utest, itest

### Match Safe Numeric Upcasts
`dsn~match-safe-numeric-upcasts~1`

**Given** upcast-only matching is selected
**When** the factory creates a matcher for a numeric expected value
**Then** it combines value matching with numeric widening validation

Covers:
- scn~upcast-only-cell-matching-matches-safe-upcasts~1

Needs: impl, utest, itest

### Delegate Nested Cell Matching
`dsn~delegate-nested-cell-matching~1`

**Given** an expected cell is a Hamcrest matcher
**When** the structure matcher prepares its expected rows
**Then** it uses the supplied matcher directly

Covers:
- scn~custom-value-matchers-match-cells~1

Needs: impl, itest

### Match Cells With a Numeric Tolerance
`dsn~match-cells-with-numeric-tolerance~1`

**Given** an expected cell has a numeric tolerance
**When** the structure matcher prepares its expected rows
**Then** it creates a tolerance-aware value matcher

Covers:
- scn~custom-value-matchers-match-cells~1

Needs: impl, itest

### Read Temporal Cells With a Calendar
`dsn~read-temporal-cells-with-calendar~1`

**Given** a calendar is configured
**And** a cell is a JDBC date or timestamp
**When** the structure matcher reads the cell
**Then** it uses the calendar-aware JDBC getter

Covers:
- scn~calendar-decodes-temporal-values~1

Needs: impl, itest

### Read Temporal Cells With the Default Calendar
`dsn~read-temporal-cells-with-default-calendar~1`

**Given** no calendar is configured
**And** a cell is a JDBC date or timestamp
**When** the structure matcher reads the cell
**Then** it keeps the JDBC value and logs a calendar warning

Status: draft

Covers:
- scn~default-calendar-decodes-temporal-values~1

Needs: impl, itest

### Render Temporal Mismatch Values in UTC
`dsn~render-temporal-mismatch-values-in-utc~1`

**Given** a JDBC date or timestamp appears in a mismatch description
**When** the cell matcher renders the value
**Then** it renders the value in UTC

Status: draft

Covers:
- scn~temporal-mismatch-values-use-utc~1

Needs: impl, utest
