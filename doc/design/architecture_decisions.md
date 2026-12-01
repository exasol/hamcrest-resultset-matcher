# Architecture Decisions

## Hamcrest Matcher Integration

The public APIs extend or compose Hamcrest matchers so callers use standard `assertThat` assertions and receive Hamcrest descriptions.

## Forward-Only Result Sets

Matchers consume result sets as they iterate. They collect only the state required to describe a mismatch and do not rewind result sets.
