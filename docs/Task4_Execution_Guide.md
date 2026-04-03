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
`mvn -Dgroups=fast test`
`mvn -Dgroups=slow test`
`mvn -Dgroups=integration test`

### 3) Run custom suite classes only
`mvn -Dtest=FastSuite test`
`mvn -Dtest=IntegrationSuite test`
`mvn -Dtest=FullSuite test`

## Notes
If your Maven setup ignores `-Dgroups`, use suite class execution (`-Dtest=...`) which is fully supported in this project.
