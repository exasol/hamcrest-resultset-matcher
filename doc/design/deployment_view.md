# Deployment View

## Deployment Environment

The library is built as a Maven JAR and used on the test classpath of Java database applications.

## Runtime Nodes

* A Java test process loads the matcher JAR.
* A JDBC driver connects the test process to a database and exposes result sets.

## Deployment Diagram

```plantuml
@startuml
node "Java Test Process" {
  component "Hamcrest ResultSet Matcher"
  component "JDBC Driver"
  
  "Hamcrest ResultSet Matcher" -r-> "JDBC Driver""
}
database "Database"
"JDBC Driver" -r-> "Database"
@enduml
```

## Deployment Strategy

Consumers declare the Maven artifact as a test-scoped dependency. Maven builds Java 11-compatible artifacts with a Java 21 primary build.
