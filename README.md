# Factory Robot Hazard Analyzer

## Project Overview

The **Factory Robot Hazard Analyzer** is a Java-based application designed to evaluate potential safety risks associated with industrial robots operating in factory environments.

The system determines a hazard risk score using three important parameters: **arm precision, worker density, and machinery condition**. It validates user inputs, maps machinery conditions to their corresponding risk factors, and calculates the overall hazard score.

The project is developed incrementally through eight use cases, progressing from a basic console application to a modular, object-oriented design.

## Objectives

- Analyze potential safety risks associated with factory robots.
- Accept robot-related parameters through console input.
- Calculate hazard risk scores using the provided inputs.
- Validate user inputs before performing calculations.
- Implement custom exception handling for invalid inputs.
- Map machinery conditions to appropriate risk factors.
- Apply object-oriented programming principles.
- Maintain a structured development workflow using Git and GitHub.

## Use Cases Implemented

### UC1 – Display Static Hazard Message
- Display the application name when the program starts.
- Introduce the Factory Robot Hazard Analyzer through a console message.

### UC2 – Accept Robot Hazard Inputs
- Accept arm precision, worker density, and machinery state from the user.
- Use Java's `Scanner` class for console input.
- Display the values entered by the user.

### UC3 – Calculate Hazard Risk Score
- Calculate the hazard risk score using the three input parameters.
- Apply the risk calculation without input validation at this stage.

### UC4 – Introduce Validation Using Conditional Logic
- Validate arm precision, worker density, and machinery state using `if-else` statements.
- Display appropriate error messages for invalid inputs.
- Calculate the risk score only when all inputs are valid.

### UC5 – Refactor Validation into a Separate Method
- Move validation and risk calculation into `calculateHazardRisk()`.
- Pass the three input parameters to the method.
- Return the calculated hazard score.
- Simplify the `main()` method through method-level separation.

### UC6 – Introduce Custom Exception: RobotSafetyException
- Create a user-defined exception named `RobotSafetyException`.
- Throw the exception when an input fails validation.
- Handle exceptions using `try-catch` blocks.
- Display meaningful error messages to the user.

### UC7 – Machinery State Risk Mapping
- Introduce a dedicated mechanism for machinery condition risk mapping.
- Assign risk factors based on machinery state:

| Machinery State | Risk Factor |
|---|---:|
| Worn | 1.3 |
| Faulty | 2.0 |
| Critical | 3.0 |

- Raise `RobotSafetyException` when an unsupported machinery state is entered.

### UC8 – Fully Modular and OOP-Compliant Hazard Analyzer
- Refactor the application into separate classes based on responsibilities.
- Use `FactoryRobotHazardAnalyzer` to manage user interaction.
- Use `RobotHazardAuditor` for input validation, machinery risk mapping, and hazard score calculation.
- Use `RobotSafetyException` for consistent handling of invalid inputs.
- Improve maintainability, readability, and code reusability through modular design.

## Project Structure

```text
Factory-Robot-Hazard-Analyzer/
│
└── src/
    ├── FactoryRobotHazardAnalyzer.java
    ├── RobotHazardAuditor.java
    └── RobotSafetyException.java
```

## Technologies Used

- Java
- Oracle OpenJDK
- IntelliJ IDEA
- Git
- GitHub

## Java Concepts Applied

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Methods and Method Decomposition
- Conditional Statements
- User Input Using Scanner
- Exception Handling
- Custom Exceptions
- Modular Programming
- Separation of Responsibilities

## Git Branching Strategy

The project follows a feature-based Git workflow to implement and track each use case independently.

| Branch | Purpose |
|---|---|
| `main` | Project documentation |
| `develop` | Integrated development branch |
| `feature/UC1-display-static-message` | Display the application message |
| `feature/UC2-accept-inputs` | Accept robot hazard inputs |
| `feature/UC3-calculate-hazard-risk` | Calculate hazard risk score |
| `feature/UC4-input-validation` | Introduce input validation |
| `feature/UC5-refactor-validation` | Refactor validation into a separate method |
| `feature/UC6-custom-exception` | Implement custom exception handling |
| `feature/UC7-machinery-risk-mapping` | Map machinery states to risk factors |
| `feature/UC8-modular-oops-design` | Implement modular OOP architecture |

Each use case is developed in its own feature branch and merged into `develop` after implementation.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/angirasny7/Factory-Robot-Hazard-Analyzer.git
```

2. Navigate to the project directory:

```bash
cd Factory-Robot-Hazard-Analyzer
```

3. Open the project in IntelliJ IDEA.

4. Configure the Java JDK.

5. Compile the Java source files from the project root:

```bash
javac -d out .\src\*.java
```

6. Run the application:

```bash
java -cp out FactoryRobotHazardAnalyzer
```

7. Follow the console instructions and provide the required robot hazard parameters.

## Learning Outcomes

- Developed a Java application incrementally through multiple use cases.
- Practiced input handling and conditional validation.
- Learned to design and implement custom exceptions.
- Applied modular programming and object-oriented design principles.
- Understood separation of responsibilities across multiple classes.
- Gained practical experience with Git branching, merging, and version control.
- Improved code readability, maintainability, and reusability.