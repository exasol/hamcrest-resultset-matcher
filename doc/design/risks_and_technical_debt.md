# Risks and Technical Debt

## Risks

* Unordered matching evaluates result rows against every expected row and grows quadratically with the number of rows.
* Reading temporal JDBC values without a configured calendar depends on the test system time zone.

## Technical Debt

* `matchesFuzzily()` remains as a deprecated compatibility API; callers use `matches(TypeMatchMode.NO_JAVA_TYPE_CHECK)`.
