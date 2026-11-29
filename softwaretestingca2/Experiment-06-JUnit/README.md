# Experiment 6: JUnit Unit Testing

## Aim
Test the arithmetic methods of Calculator using JUnit 4.

## Prerequisites
JDK 17+ and Apache Maven. Check in VS Code PowerShell:
```powershell
java -version
mvn -version
```

## Execute
Open PowerShell in this folder (where `pom.xml` is located):
```powershell
mvn test
```
Maven downloads JUnit automatically.

## Tests
Addition (6+4=10), subtraction (6-4=2), multiplication (6×4=24), division (8/4=2), and division by zero (expects IllegalArgumentException).

## Expected result
Maven reports 5 tests, 0 failures, 0 errors, and BUILD SUCCESS.
