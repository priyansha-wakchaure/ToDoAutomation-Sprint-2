# ToDo Application Automation Testing

## Project Overview
This project focuses on automating the main functionalities of a simple ToDo Application using Selenium WebDriver, Java and TestNG.

The application allows users to add, edit, complete and delete daily tasks.

## Technologies Used
- HTML – Application structure
- CSS – Application styling
- JavaScript – Application functionality
- Java – Automation programming language
- Selenium WebDriver – Browser automation
- TestNG – Test execution and test management
- Maven – Project and dependency management

## Automated Test Cases

| Test Case ID | Test Scenario |
|---|---|
| TC01 | Add a new task |
| TC02 | Mark a task as completed |
| TC03 | Edit an existing task |
| TC04 | Delete a task |
| TC05 | Validate empty task input |

## Project Structure

```text
ToDoAutomationProject/
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/todo/tests/
│       │       ├── BaseTest.java
│       │       └── ToDoTest.java
│       │
│       └── resources/
│           └── testng.xml
│
├── Test_Documentation/
│   ├── ToDo_Application_SRS_Final.pdf
│   ├── ToDo_Test_Scenarios_Corrected.xlsx
│   ├── ToDo_Test_Cases_Corrected.xlsx
│   ├── ToDo_Automation_Task_Identification_Corrected.xlsx
│   └── Bug_Report.xlsx
│
├── TODO.html
├── pom.xml
├── README.md
└── .gitignore
```

## Test Execution Results

- Total Test Cases: 5
- Passed: 5
- Failed: 0
- Skipped: 0

## Learning Outcomes
- Understanding Selenium WebDriver.
- Locating web elements.
- Performing browser actions.
- Using TestNG annotations and assertions.
- Executing automated test cases.

## Author
Priyansha Wakchaure
