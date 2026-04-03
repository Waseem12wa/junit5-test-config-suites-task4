# Task 4 Execution Guide

## Implemented Requirements
- Parallel execution enabled via:
  - `src/test/resources/junit-platform.properties`
  - Maven Surefire `configurationParameters`
- Test grouping using tags:
  - `@Tag("fast")`
  - `@Tag("slow")`
  - `@Tag("integration")`
- Custom suites:
  - `FastSuite`
  - `IntegrationSuite`
  - `FullSuite`
- Ordering:
  - `@TestMethodOrder(MethodOrderer.OrderAnnotation.class)`
  - `@Order`
- Parameterized testing:
  - `@ParameterizedTest` in `CalculatorFastTest`

## Run Commands
### 1) Full suite
`mvn test`

### 2) Individual group by tag
`mvn -Pfast-tests test`
`mvn -Pslow-tests test`
`mvn -Pintegration-tests test`

### 3) Run custom suite classes only
`mvn -Dtest=FastSuite test`
`mvn -Dtest=IntegrationSuite test`
`mvn -Dtest=FullSuite test`

## Notes
Tag-based group execution is wired through Maven profiles in `pom.xml` for reliable filtering.
