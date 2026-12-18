# Placement Eligibility Decision Engine

A Java OOP project that checks whether a candidate is eligible for a selected job at runtime.

## Features

- Runtime candidate input (name, percentage, backlogs, graduation year)
- Runtime candidate skills
- Runtime multiple job inputs using arrays
- Runtime job selection from available jobs
- Rule-based eligibility checks:
  - Percentage eligibility
  - Backlog eligibility
  - Graduation year eligibility
  - Skill eligibility
- Formatted eligibility result output

## OOP Concepts Used

- Encapsulation
- Abstraction
- Inheritance
- Method Overriding
- Polymorphism
- HAS-A Relationship

## Project Structure

- `src/main.java` - controls application flow and runtime input/output
- `src/Candidate.java` - stores candidate details and skills
- `src/Job.java` - stores job requirements and required skills
- `src/EligibilityRule.java` - abstract base class for all eligibility rules
- `src/PercentageRule.java` - checks minimum percentage
- `src/BacklogRule.java` - checks maximum allowed backlogs
- `src/GraduationYearRule.java` - checks required graduation year
- `src/SkillRule.java` - checks required skills
- `src/EligibilityChecker.java` - evaluates all rules and prints results

## Compile

```bash
javac src/*.java
```

## Run

```bash
java -cp src main
```
