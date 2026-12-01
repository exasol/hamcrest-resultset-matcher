# Building Block View

## Component Overview

```plantuml
@startuml
component "Hamcrest assertion" as Hamcrest
component "ResultSetMatcher" as ResultSetMatcher
component "ResultSetStructureMatcher" as StructureMatcher
component "CellMatcherFactory" as Factory
database "JDBC ResultSet" as ResultSet
Hamcrest --> ResultSetMatcher
Hamcrest --> StructureMatcher
StructureMatcher --> Factory
ResultSetMatcher --> ResultSet
StructureMatcher --> ResultSet
@enduml
```

## Components

### Result-Set Matcher

`ResultSetMatcher` compares metadata, rows, and supported JDBC cell types of two result sets.

### Structure Matcher and Builder

`ResultSetStructureMatcher.Builder` records expected column descriptions, rows, ordering, calendar, tolerance, and type mode. The matcher evaluates that definition against one result set.

### Cell Matchers

`CellMatcherFactory` combines value matching with strict or upcast type matching. `FuzzyCellMatcher` handles comparable values and tolerances; `UpcastOnlyCellMatcher` validates numeric widening.
