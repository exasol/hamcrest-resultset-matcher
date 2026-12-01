# Crosscutting Concepts

## Domain Model

A result set has ordered columns and rows. An expected table has column descriptions and expected rows. A cell matcher evaluates one expected cell against one actual value.

## Configuration

Fluent builder methods configure expected column types, row order, type mode, numeric tolerance, and temporal calendar per matcher.

## Error Handling

JDBC exceptions during assertion evaluation become `AssertionError`s. Matchers preserve information required for Hamcrest mismatch descriptions.

## Logging and Observability

The structure matcher logs one warning when it reads a date or timestamp without a configured calendar.

## Security and Privacy

The library neither authenticates nor sends data over the network. Mismatch descriptions can contain result-set values supplied to the matcher.
