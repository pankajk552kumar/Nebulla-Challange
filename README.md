# Nebula QA Challenge – Patent Date Difference Automation

##  Problem Statement
Design and implement an automation script to:
- Navigate to [WIPO Pat-INFORMED](https://www.wipo.int/patinformed/en/).
- Search for a given patent (via command line argument).
- Open the first result.
- Extract *Filing Date, **Publication Date, and **Grant Date*.
- Calculate the difference between the dates in days.
- Print the results in a readable format.

Example:

Publication date: 2024-06-19
Grant date: 2025-01-20
Filing date: 2025-03-11
Difference between Publication and Grant date: 180 days.
Difference between Publication and Filing date: 80 days.
Difference between Grant and Filing date: 480 days.

---

##  Project Structure

com.nebullachallenge.framework
│── pom.xml
│── README.md
│
├── src
│ ├── main
│ │ ├── java
│ │ │ ├── base
│ │ │ │ └── BaseTest.java
│ │ │ ├── pages
│ │ │ │ └── PatentDetailsPage.java
│ │ │ └── utils
│ │ │ ├── DateUtility.java
│ │ │ ├── PropertyOperations.java
│ │ │ └── WaitUtility.java
│ │ │
│ │ └── resources
│ │ └── configfile
│ │ └── config.properties
│ │
│ └── test
│ ├── java
│ │ ├── hooks
│ │ │ └── ApplicationHooks.java
│ │ ├── runners
│ │ │ └── TestRunner.java
│ │ └── stepDefinitions
│ │ └── PatentStepDef.java
│ │
│ └── resources
│ └── features
│ └── Patent.feature
│
├── target/
├── test-output/

---

##  Technologies Used
- *Language*: Java 17+  
- *Automation*: Selenium 4  
- *Framework*: Cucumber BDD  
- *Build Tool*: Maven  
- *Driver Management*: WebDriverManager  

---

##  How to Run
1️ Clone the Repository
```bash
git clone https://github.com/pankajk552kumar/Nebulla-Challange.git
cd nebula-challenge

2️. Run Test with command
   -->mvn clean test
    OR
   Run Test through:-
   -->Test Runner class

3. Reports
   After execution, view the report at:
   target/cucumber-report.html

Author: Pankaj Kumar
Role: QA Automation Engineer (SDET)
Submission for: Adapt Ready QA Challenge [Nebula]
