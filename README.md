\# DCIT 201 – Assignment 1: Java OOP



//Student Name: Felix Offei
//Student ID: 22441193
//Course: DCIT 201 Assignment 



\*\*GitHub Repository:\*\* https://github.com/Lilian56-del/dcit201-assignment1-java-22473284



\## Project Overview



This repository contains four Java programming assignments demonstrating the fundamental Object-Oriented Programming (OOP) principles:



1\. Encapsulation

2\. Inheritance

3\. Polymorphism

4\. Abstraction



Each question is contained in its own folder and includes Java source files and a test program.



\## Question 1: Encapsulation



\*\*Folder:\*\* `Q1 Encapsulation`



This question implements a Mobile Money Wallet using encapsulation.



The `MoMoWallet` class uses private fields to protect wallet information, including the owner's name, phone number, PIN, balance, withdrawn amount and transaction count.



The class provides methods for depositing, withdrawing, transferring money and changing the PIN.



\*\*Why are setters and getPin() not provided?\*\*



Setters and a PIN getter are not provided because they could allow unauthorized changes or expose sensitive information. Controlled methods ensure that validation is performed before wallet information is changed.



\*\*What is the danger of making balance public?\*\*



Making the balance public would allow other classes to change it directly without following the wallet's validation rules. This could lead to incorrect balances and unauthorized transactions.



\*\*Testing:\*\* `WalletTest.java`



\## Question 2: Inheritance



\*\*Folder:\*\* `Q2 Inheritance`



This question demonstrates inheritance using a vehicle management system.



The `Vehicle` class serves as the parent class, while the following classes inherit from it:



\- `Trotro`

\- `Taxi`

\- `IntercityBus`

\- `VipBus`



Inheritance allows the subclasses to reuse common vehicle properties and methods while implementing their own specific behaviour.



\*\*Class hierarchy:\*\*



```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

```



\*\*Why does overriding getRegistrationNumber() in Taxi cause a compiler error?\*\*



The `getRegistrationNumber()` method is declared final in the parent class. Java does not allow a final method to be overridden by a subclass.



\*\*Testing:\*\* `VehicleTest.java`



\## Question 3: Polymorphism



\*\*Folder:\*\* `Q3 Polymorphism`



This question demonstrates polymorphism through an employee payroll system.



The classes include:



\- `Employee`

\- `HourlyEmployee`

\- `CommissionEmployee`

\- `Intern`

\- `Payroll`



\*\*Compile-time and runtime polymorphism\*\*



Compile-time polymorphism occurs when overloaded methods are selected based on their method signatures and arguments.



Runtime polymorphism occurs when an overridden method is selected according to the actual object type at runtime.



The `calculateBonus()` overloaded methods demonstrate compile-time polymorphism, while overridden employee behaviour demonstrates runtime polymorphism.



\*\*How does Employee\[] demonstrate dynamic dispatch?\*\*



An array of `Employee` references can hold objects of different employee subclasses. When an overridden method is called through an `Employee` reference, Java executes the implementation belonging to the actual object.



\*\*Testing:\*\* `PayrollTest.java`



\## Question 4: Abstraction



\*\*Folder:\*\* `Q4 Abstraction`



This question demonstrates abstraction using a notification management system.



The abstract `Notification` class provides a common structure for notification types.



The following classes implement different notification behaviours:



\- `SmsNotification`

\- `EmailNotification`

\- `PushNotification`



The `Schedulable` interface defines scheduling behaviour, while `NotificationService` manages notification operations.



\*\*Why does new Notification(...) cause a compiler error?\*\*



An abstract class cannot be instantiated directly. Objects must be created from concrete subclasses that implement the required abstract methods.



\*\*Difference between an abstract class and an interface\*\*



An abstract class can contain instance fields, constructors, concrete methods and abstract methods. An interface defines a contract that implementing classes must follow and can support multiple implementation by a class.



\*\*Testing:\*\* `NotificationTest.java`



\## How to Compile and Run



Each question is independent and should be compiled from its respective `src` folder.



Use the following commands for each question:



\### Q1



```powershell

cd "Q1 Encapsulation/src"

javac \*.java

java WalletTest

```



\### Q2



```powershell

cd "Q2 Inheritance/src"

javac \*.java

java VehicleTest

```



\### Q3



```powershell

cd "Q3 Polymorphism/src"

javac \*.java

java PayrollTest

```



\### Q4



```powershell

cd "Q4 Abstraction/src"

javac \*.java

java NotificationTest

```



\## Test Results



Each test program creates objects and demonstrates the required functionality of its respective classes.



The test programs are:



\- `WalletTest`

\- `VehicleTest`

\- `PayrollTest`

\- `NotificationTest`



Actual program output should be recorded here after running each test program.



\## AI Usage Statement



AI tools were used during the assignment process for programming concept explanations, troubleshooting errors and guidance with Git and GitHub. The submitted work was reviewed and tested by the student.



\## Conclusion



This assignment demonstrates the four major Object-Oriented Programming principles in Java: encapsulation, inheritance, polymorphism and abstraction. Each question applies these principles through practical examples and independent test programs.

