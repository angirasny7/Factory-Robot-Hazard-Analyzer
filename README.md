# Factory-Robot-Hazard-Analyzer-System

The Factory Robot Hazard Analyzer System is designed to assess potential safety risks associated with factory robots using three parameters: arm precision, worker density, and machinery condition.

## Use Case 1: Display Static Hazard Message

### Description

Introduces the application by displaying its name on the console. Whenever the program starts, it prints "Factory Robot Hazard Analyzer" to identify the system.

## Use Case 2: Accept Robot Hazard Inputs

### Description

Takes the necessary details from the user through Java's Scanner class. These details include arm precision, worker density, and machinery state. The application then prints the values entered by the user without checking their validity.

## Use Case 3: Calculate Hazard Risk Score

### Description

Uses the three inputs supplied by the user to determine the robot's hazard risk score. At this stage, the program assumes that all entered values are correct and directly applies the risk calculation formula.

## Use Case 4: Introduce Validation Using Conditional Logic

### Description

Adds input checks using if-else statements to ensure that arm precision, worker density, and machinery state meet the required conditions. When an invalid value is found, the corresponding error message is displayed. The risk score is calculated only when all inputs pass validation.

## Use Case 5: Refactor Validation into a Separate Method

### Description

Improves the program structure by moving input verification and risk score computation into a dedicated `calculateHazardRisk()` method. This method receives the three input parameters, checks their validity, and returns the calculated score. As a result, the `main()` method becomes simpler and easier to follow.

## Use Case 6: Introduce Custom Exception - RobotSafetyException

### Description

Adds a user-defined exception named `RobotSafetyException` for managing invalid hazard inputs. Whenever validation fails, the `calculateHazardRisk()` method raises this exception with the relevant error message. The `main()` method catches it through a try-catch block and displays the message to the user.

## Use Case 7: Machinery State Risk Mapping

### Description

Introduces a dedicated mechanism for determining the risk factor associated with each machinery condition. The system assigns factors of 1.3, 2.0, and 3.0 to Worn, Faulty, and Critical states, respectively. If the user enters a state outside these supported options, a `RobotSafetyException` is raised.

## Use Case 8: Fully Modular and OOPS-Compliant Hazard Analyzer

### Description

Transforms the application into a modular, object-oriented system by distributing responsibilities across separate classes. The `FactoryRobotHazardAnalyzer` class manages user interaction, while `RobotHazardAuditor` performs input validation, machinery risk mapping, and hazard score calculation. The custom `RobotSafetyException` ensures that invalid inputs are handled consistently.