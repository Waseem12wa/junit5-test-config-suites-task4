# Task 4 - Test Configuration, Parallel Execution and Suites

This project demonstrates:
- JUnit 5 parallel execution configuration
- Tag-based grouping (`fast`, `slow`, `integration`)
- Custom test suites
- Ordered tests and parameterized tests

## Run
- Full suite: `mvn test`
- Fast tag only: `mvn -Dgroups=fast test`
- Slow tag only: `mvn -Dgroups=slow test`
- Integration tag only: `mvn -Dgroups=integration test`
