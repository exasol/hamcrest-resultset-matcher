package com.exasol.matcher;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.endsWith;
import static org.hamcrest.Matchers.equalTo;

import java.sql.*;
import java.util.UUID;

import org.junit.jupiter.api.*;

/**
 * This integration test runs cell content matching tests against the H2 database.
 */
class CellValueMatcherIT extends AbstractCellValueMatcherTest {
    private Connection connection;

    @BeforeEach
    void beforeEach() throws SQLException {
        this.connection = DriverManager.getConnection("jdbc:h2:mem:" + UUID.randomUUID());
        this.statement = this.connection.createStatement();
    }

    @AfterEach
    void afterEach() throws SQLException {
        if (this.connection != null) {
            this.connection.close();
        }
    }

    @Override
    protected String getTestTableName() {
        return "T";
    }

    // [itest->dsn~match-strict-cell-types~1]
    @Test
    void testMatchIntegerToJavaInteger() {
        assertTypeStrictMatch("INTEGER", "1001", 1001);
    }

    // [itest->dsn~match-safe-numeric-upcasts~1]
    @Test
    void testFuzzyUpcastOnlyMismatch() {
        final AssertionError error = assertTypeFuzzyMismatch("INTEGER", "12",
                UpcastOnlyCellMatcher.isOnlyUpcastTo((short) 12));
        assertThat(error.getMessage(), endsWith(
                "The actual type is bigger than the expected. You can disable this check by using the NO_JAVA_TYPE_CHECK fuzzy-mode."));
    }

    // [itest->dsn~match-safe-numeric-upcasts~1]
    @Test
    void testFuzzyUpcastOnlyMismatchToFloat() {
        final AssertionError error = assertTypeFuzzyMismatch("INTEGER", "12",
                UpcastOnlyCellMatcher.isOnlyUpcastTo(12.0f));
        assertThat(error.getMessage(), endsWith(
                "Illegal upcast. Upcasts are only allowed from non floating types <= short to float and from types <= integer to double."));
    }

    // [itest->dsn~match-safe-numeric-upcasts~1]
    @Test
    void testFuzzyUpcastOnlyMatchToDouble() {
        assertTypeFuzzyMatch("INTEGER", "12", UpcastOnlyCellMatcher.isOnlyUpcastTo(12.0d));
    }

    // [itest->dsn~match-values-without-java-type-checks~1]
    @Test
    void testFuzzyMatchVarcharToInt() {
        assertTypeFuzzyMatch("VARCHAR(5)", "'12'", FuzzyCellMatcher.fuzzilyEqualTo(12));
    }

    // [itest->dsn~match-values-without-java-type-checks~1]
    @Test
    void testFuzzyMatchIntegerToVarchar() {
        assertTypeFuzzyMatch("INTEGER", "12", FuzzyCellMatcher.fuzzilyEqualTo("12"));
    }

    // [itest->dsn~match-values-without-java-type-checks~1]
    @Test
    void testFuzzyMismatchVarcharToInt() {
        final AssertionError assertionError = assertTypeFuzzyMismatch("VARCHAR(5)", "'test'",
                FuzzyCellMatcher.fuzzilyEqualTo(12));
        assertThat(assertionError.getMessage(), equalTo("""

                Expected: ResultSet with <1> rows and <1> columns
                     \
                but: ResultSet with <1> rows and <1> columns where content deviates starting row <1>, column <1>: \
                expected was a value equal to <12> but  was "test\""""));
    }

    // [itest->dsn~match-safe-numeric-upcasts~1]
    @Test
    void testFuzzyUpcastOnlyMatchToInteger() {
        assertTypeFuzzyMatch("INTEGER", "12", UpcastOnlyCellMatcher.isOnlyUpcastTo(12));
    }

    // [itest->dsn~match-safe-numeric-upcasts~1]
    @Test
    void testFuzzyUpcastOnlyMatchToLong() {
        assertTypeFuzzyMatch("INTEGER", "12", UpcastOnlyCellMatcher.isOnlyUpcastTo(12L));
    }

    // [itest->dsn~match-values-without-java-type-checks~1]
    @Test
    void testFuzzyMatchNullValue() {
        assertTypeFuzzyMatch("VARCHAR(10)", null, FuzzyCellMatcher.fuzzilyEqualTo(null));
    }

}
