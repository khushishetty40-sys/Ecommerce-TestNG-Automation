# 🛒 E-Commerce Testing Project

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-red?logo=apachemaven)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-green)
![Eclipse](https://img.shields.io/badge/IDE-Eclipse-purple?logo=eclipseide)
![OOP](https://img.shields.io/badge/Concept-OOP-blue)
![Level](https://img.shields.io/badge/Level-Beginner-brightgreen)

## 📖 About the Project

The E-Commerce Testing Project is a simple Java-based project developed to understand software testing using Maven, TestNG, POJO classes and Object-Oriented Programming concepts.

The project simulates basic functionalities of an online shopping application and checks whether they work according to the expected conditions.

This project is designed for beginners who want to understand Java programming and automated functional testing.

## 👩‍💻 Developer Information

| Details | Information |
|---|---|
| Student Name | Khushi Shetty |
| AF Code | AF05376655 |
| Project | E-Commerce Testing |
| Sprint | Sprint 02 |
| Language | Java |
| Testing Framework | TestNG |
| Build Tool | Maven |
| IDE | Eclipse |

## 🎯 Project Objectives

- Understand the basic concepts of software testing.
- Learn Object-Oriented Programming in Java.
- Understand POJO classes.
- Perform positive and negative testing.
- Learn TestNG annotations and assertions.
- Execute automated test cases using Maven.
- Understand actual and expected results.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| ☕ Java 17 | Writing application logic |
| 📦 Maven | Managing dependencies and executing tests |
| 🧪 TestNG | Automated testing |
| 💻 Eclipse IDE | Writing and executing Java code |
| 📚 OOP | Organizing and reusing code |
| 🔧 POJO | Storing customer information |
| 🐙 GitHub | Source code management |

## 📂 Project Structure

```text
EcommerceProject/
│
├── src/main/java/
│   └── com.main/
│       ├── Customer.java
│       ├── Shopping.java
│       └── ShoppingService.java
│
├── src/test/java/
│   └── com.test/
│       └── ShoppingTest.java
│
├── target/
├── pom.xml
└── README.md
```

## 📝 Description of Java Files

### 1️⃣ Customer.java — POJO Class

This class stores customer information using private variables, getter methods and setter methods.

Customer information includes:

- Name
- Email
- Password

Example:

```java
Customer c = new Customer();
c.setName("khushi");
c.setEmail("khushi@example.com");
c.setPassword("demo123");
```

The values can be retrieved using getter methods.

```java
System.out.println(c.getName());
```

Output:

```text
khushi
```

OOP Concept: Encapsulation.

### 2️⃣ Shopping.java — Abstract Class

This class declares the basic methods required for the shopping application.

The methods include:

- login()
- register()
- product()
- payment()
- logout()

Example:

```java
public abstract boolean login(String name, String pass);
```

The product validation method is implemented directly inside this class.

OOP Concept: Abstraction.

### 3️⃣ ShoppingService.java — Service Class

This class contains the actual application logic using simple if-else conditions.

It inherits the Shopping class.

```java
public class ShoppingService extends Shopping
```

It performs login, registration, payment and logout validation.

The product method is inherited from the Shopping class.

OOP Concepts:

- Inheritance
- Method Overriding
- Code Reusability

### 4️⃣ ShoppingTest.java — Testing Class

This class contains automated test cases written using TestNG.

Example:

```java
Shopping shop = new ShoppingService();
```

The parent class reference is used to create a child class object.

OOP Concept: Runtime Polymorphism.

Example test case:

```java
@Test
public void validLogin() {
    Assert.assertTrue(shop.login("khushi", "demo123"));
    System.out.println("Valid Login Passed");
}
```

If the login method returns true, the test case passes.

### 5️⃣ pom.xml — Maven Configuration

This file contains project configuration, dependencies and plugins.

It is responsible for:

- Downloading TestNG dependencies.
- Configuring Java 17.
- Compiling Java code.
- Executing automated test cases.
- Generating test reports.

## 🔄 Project Workflow

```mermaid
flowchart TD
    A[Start Maven Test] --> B[ShoppingTest.java]
    B --> C[ShoppingService.java]
    C --> D[Customer.java - POJO]
    C --> E[Shopping.java - Parent Class]
    D --> F[Validate Input]
    E --> F
    F --> G[Return True or False]
    G --> H[Compare Expected Result]
    H --> I{Assertion Successful?}
    I -->|Yes| J[Test Passed]
    I -->|No| K[Test Failed]
    J --> L[Generate Test Report]
    K --> L
```

## ⚙️ Project Functionalities

### 🔐 1. Login Module

The login module checks whether the entered name and password match the stored customer details.

Condition:

- Name must be correct.
- Password must be correct.

Example:

```java
shop.login("khushi", "demo123");
```

Output:

```text
true
```

Invalid example:

```java
shop.login("khushi", "wrong123");
```

Output:

```text
false
```

| Name | Password | Result |
|---|---|---|
| Correct | Correct | ✅ Valid |
| Correct | Incorrect | ❌ Invalid |
| Incorrect | Correct | ❌ Invalid |
| Empty | Empty | ❌ Invalid |

### 📝 2. Registration Module

The registration module validates customer information.

Conditions:

- Name must not be empty.
- Email must contain @.
- Email must contain a dot.
- Password must contain at least 6 characters.

Valid example:

```java
shop.register("riya", "riya@example.com", "riya123");
```

Output:

```text
true
```

Invalid example:

```java
shop.register("riya", "riyaexample.com", "123");
```

Output:

```text
false
```

| Scenario | Expected Result |
|---|---|
| Valid customer details | true |
| Empty details | false |
| Invalid email | false |
| Short password | false |

### 📦 3. Product Module

The product module checks whether the entered product ID is valid.

Valid product IDs range from 1 to 30.

```java
shop.product(15);
```

Output:

```text
true
```

Invalid example:

```java
shop.product(31);
```

Output:

```text
false
```

| Product ID | Result |
|---|---|
| 0 | ❌ Invalid |
| 1 | ✅ Valid |
| 15 | ✅ Valid |
| 30 | ✅ Valid |
| 31 | ❌ Invalid |

### 💳 4. Payment Module

The payment module checks whether the entered payment amount is equal to the total bill amount.

Conditions:

- Amount must be greater than zero.
- Amount must be equal to the total bill.

Example:

```java
shop.payment(500, 500);
```

Output:

```text
true
```

Invalid example:

```java
shop.payment(300, 500);
```

Output:

```text
false
```

| Paid Amount | Total Amount | Result |
|---|---|---|
| 500 | 500 | Valid |
| 300 | 500 | Invalid |
| 600 | 500 | Invalid |
| 0 | 500 | Invalid |

Note: The payment module is intended for manual testing in this project.

### 🚪 5. Logout Module

The logout module checks the given login status.

```java
shop.logout(true);
```

Output:

```text
true
```

```java
shop.logout(false);
```

Output:

```text
false
```

| Login Status | Logout Result |
|---|---|
| true | Valid |
| false | Invalid |

## 🧠 OOP Concepts Used

### 🔒 Encapsulation

Encapsulation means keeping variables private and accessing them using getter and setter methods.

Implemented in Customer.java.

```java
private String name;
```

### 🎭 Abstraction

Abstraction means declaring required functionality without exposing all implementation details.

Implemented in Shopping.java.

```java
public abstract class Shopping
```

### 🧬 Inheritance

Inheritance allows a child class to use the properties and methods of its parent class.

Implemented in ShoppingService.java.

```java
public class ShoppingService extends Shopping
```

### 🔄 Polymorphism

Polymorphism allows a parent class reference to refer to a child class object.

Implemented in ShoppingTest.java.

```java
Shopping shop = new ShoppingService();
```

### ✏️ Method Overriding

Method overriding allows the child class to provide its own implementation of a parent class method.

```java
@Override
public boolean logout(boolean status) {
    return status;
}
```

## 🧪 TestNG Annotations Used

| Annotation | Purpose |
|---|---|
| @BeforeMethod | Executes before every test case |
| @Test | Represents an individual test case |
| @AfterMethod | Executes after every test case |
| @Override | Indicates method overriding in Java |

## 🔍 TestNG Assertions

### assertTrue()

Checks whether the actual result is true.

```java
Assert.assertTrue(shop.product(15));
```

### assertFalse()

Checks whether the actual result is false.

```java
Assert.assertFalse(shop.product(31));
```

A negative test case passes when the application correctly rejects invalid input.

## 📋 Automated Test Cases

| Test ID | Module | Test Scenario | Expected Result |
|---|---|---|---|
| TC01 | Login | Valid login | true |
| TC02 | Login | Wrong password | false |
| TC03 | Login | Wrong name | false |
| TC04 | Login | Empty details | false |
| TC05 | Registration | Valid registration | true |
| TC06 | Registration | Empty details | false |
| TC07 | Registration | Invalid email | false |
| TC08 | Registration | Short password | false |
| TC09 | Product | Product ID 1 | true |
| TC10 | Product | Product ID 15 | true |
| TC11 | Product | Product ID 30 | true |
| TC12 | Product | Product ID 31 | false |
| TC13 | Logout | Valid logout | true |
| TC14 | Logout | Invalid logout | false |

## 📊 Test Case Summary

![Total Tests](https://img.shields.io/badge/Total%20Tests-14-blue)
![Positive Tests](https://img.shields.io/badge/Positive%20Tests-6-green)
![Negative Tests](https://img.shields.io/badge/Negative%20Tests-8-orange)

| Module | Positive | Negative | Total |
|---|---:|---:|---:|
| Login | 1 | 3 | 4 |
| Registration | 1 | 3 | 4 |
| Product | 3 | 1 | 4 |
| Logout | 1 | 1 | 2 |
| **Total** | **6** | **8** | **14** |

```mermaid
pie showData
    title Automated Test Case Distribution
    "Login" : 4
    "Registration" : 4
    "Product" : 4
    "Logout" : 2
```

## 🚀 How to Run the Project

### Requirements

- Java JDK 17 or compatible version
- Eclipse IDE
- Maven
- Internet connection for downloading dependencies

### Using Eclipse IDE

1. Open Eclipse IDE.
2. Click File → Import.
3. Select Maven → Existing Maven Projects.
4. Select the project folder.
5. Click Finish.
6. Right-click on EcommerceProject.
7. Select Maven → Update Project.
8. Click OK.
9. Right-click on EcommerceProject again.
10. Select Run As → Maven test.

### Using Command Prompt

Open the terminal inside the project folder and execute:

```bash
mvn clean test
```

## 🖥️ Sample Console Output

```text
Test Started
Valid Login Passed
Test Completed

Test Started
Wrong Password Test Passed
Test Completed

Test Started
Valid Registration Passed
Test Completed

Test Started
First Product Test Passed
Test Completed

Test Started
Invalid Product Test Passed
Test Completed
```

Expected final Maven output:

```text
[INFO] Tests run: 14
[INFO] Failures: 0
[INFO] Errors: 0
[INFO] Skipped: 0

[INFO] BUILD SUCCESS
```

The actual execution order and results may vary.

## 📄 Test Reports

After executing the Maven tests, reports can be found inside:

```text
target/surefire-reports/
```

These reports contain:

- Total executed test cases
- Passed test cases
- Failed test cases
- Skipped test cases
- Execution time
- Error information

## 📚 Learning Outcomes

After completing this project, we learned:

- Basic Java programming.
- POJO classes and constructors.
- Getter and setter methods.
- All four pillars of OOP.
- Method overriding.
- Abstract classes.
- Positive and negative testing.
- TestNG annotations.
- TestNG assertions.
- Maven dependency management.
- Automated test execution.
- Test report generation.

## ⚠️ Project Limitations

- This is a Java-based educational simulation.
- No actual shopping website is connected.
- No database is used.
- Customer registration validates details but does not save accounts.
- Login uses predefined sample credentials.
- Payment does not perform real financial transactions.
- Logout does not manage an actual user session.
- Payment is not included in the automated test cases.

## 🔮 Future Enhancements

- Database connectivity using MySQL.
- Customer registration and account storage.
- Shopping cart functionality.
- Automated payment validation.
- Selenium WebDriver integration.
- Data-driven testing.
- Graphical user interface.
- Advanced test reporting.

## 🏁 Conclusion

The E-Commerce Testing Project demonstrates how Java, Maven,
TestNG and Object-Oriented Programming concepts can be used
to perform basic automated functional testing.

The project provides practical knowledge of writing application
logic, designing test cases, validating expected results and
generating automated test reports.

It is a beginner-friendly project for understanding the
fundamentals of software testing and Java development.

---

<div align="center">

### 👩‍💻 Developed by Khushi Shetty

**AF05376655 | Sprint 02 | E-Commerce Testing Project**

⭐ Learn • Code • Test • Improve ⭐

![Made With Java](https://img.shields.io/badge/Made%20With-Java-orange?logo=openjdk)
![Tested With TestNG](https://img.shields.io/badge/Tested%20With-TestNG-green)

</div>
