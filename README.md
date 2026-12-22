DCIT 201 ASSIGNMENT

NAME: BENNIN BENJAMIN

STUDENT ID : 22484744



GitHub repository link: https://github.com/Ben-nin06/dcit201-assignment1-java-22484744



STUCTURE OF MY PROJECT

DCIT 201 ASSIGNMENTS

&#x20;q1-encapsulation

&#x20;  src

&#x20;    MoMoWallet.java

&#x20;    WalletTest.java



&#x20;q2-inheritance

&#x20;   src

&#x20;      Vehicle.java

&#x20;      Trotro.java

&#x20;      Taxi.java

&#x20;      IntercityBus.java

&#x20;      VipBus.java

&#x20;      VehicleTest.java



&#x20;q3-polymorphism

&#x20;   src

&#x20;     Employee.java

&#x20;     HourlyEmployee.java

&#x20;     CommissionEmployee.java

&#x20;     Intern.java

&#x20;     Payroll.java

&#x20;     PayrollTest.java



&#x20;q4-abstraction

&#x20;    src

&#x20;      Notification.java

&#x20;      Schedulable.java

&#x20;      SmsNotification.java

&#x20;      EmailNotification.java

&#x20;      PushNotification.java

&#x20;      NotificationService.java

&#x20;      NotificationTest.java



&#x20;.gitignore

&#x20;README.md



HOW TO COMPILE AND RUN THE PROGRAM

Each question is stored in its own folder and has a test class containing the main() method. The programs can be executed directly from IntelliJ IDEA.



STEPS TP RUN EACH PROGRAM

Open the assignment project in IntelliJ IDEA.

Expand the folder for the question you want to run.

Open its src folder.

Open the corresponding test file.

Locate the green Run icon beside the class declaration or the main() method.

Click the icon and select Run.

The program output will appear in the Run  the window 



QUESTION 1 ENCAPSULATION

Open the Folder: q1-encapsulation/src

Open theTest file: WalletTest.java

Click on the run button at the top



Question 2: Inheritance

Open the Folder: q2-inheritance/src

Open the Test file: VehicleTest.java

Click on the run button at the top



Question 3: Polymorphism

Open the Folder: q3-polymorphism/src

Open the Test file: PayrollTest.java

Click on the run button at the top



Question 4: Abstraction

Open the Folder: q4-abstraction/src

Open the test file: NotifiactionTest.java

Click on the run button at the top



PROGRAM OUTPUTS

ENCAPSULATION

The encapsulation program demonstrates how to hide data and have controlled access to private fields deposits, withdrawals, transfers, PIN validation and transaction tracking.



OUTPUT

INITIAL WALLETS

Veronica Bennin (020\*\*\*\*026): GHS 0.00

Esther Amoh (059\*\*\*\*222): GHS 0.00

Valid deposit: true

Invalid deposit: false

Wrong PIN withdrawal: false

Successful withdrawal: true

Successful transfer: true

Withdrawal above balance: false

Withdrawal above daily limit: false

PIN change: true

Invalid phone number caught: Invalid phone number

FINAL WALLETS

Veronica Bennin (020\*\*\*\*026): GHS 7651.00

Esther Amoh (059\*\*\*\*222): GHS 456.00

Veronica's transactions: 3

Esther's transactions: 1



Process finished with exit code 0



EXPLANATION

The MoMoWallet class uses private fields to protect sensitive information such as the PIN and account balance. Public methods control how the balance changes and ensure that invalid transactions are rejected.



INHERITANCE

In this program, different vehicles inherits from a parent class called Vehicle

OUTPUT

TRANSPORT FARE SYSTEM

Journey Distance: 20.0 km



Reg: GR-6521-24 | Capacity: 13 | Route: Senya-Beraku

Fare: GHS 23.00

Reg: GR-7803-25 | Capacity: 4 | A/C: Yes

Fare: GHS 60.00

Reg: GT-1234-26 | Capacity: 48 | Company: VIP Transport

Fare: GHS 65.00

Reg: GT-5678-26 | Capacity: 50 | Company: STC | Wi-Fi: Yes

Fare: GHS 135.00



Process finished with exit code 0



Class Hierarchy

&#x20;                Vehicle

&#x20;               /   |    \\

&#x20;              /    |     \\

&#x20;         Trotro   Taxi   IntercityBus

&#x20;                             |

&#x20;                           VipBus

Explanation

Vehicle is the parent class, while Trotro, Taxi and IntercityBus are subclasses. VipBus inherits from IntercityBus.



POLYMORPHISM

The program demonstrates polymorphism through method overriding and method overloading. It calculates salaries for different categories of employees.

OUTPUT

EMPLOYEE PAYROLL SYSTEM

Name: Abigail Bennin | Staff ID: EMQ001 | Role: Salaried | Pay: GHS 3900.00

Monthly Salary: GHS 3900.00

Name: Michael Amoh | Staff ID: EMP102 | Role: Hourly | Pay: GHS 5500.00

Hours Worked: 200.0

Name: Bismark Doughan | Staff ID: EMP303 | Role: Commission | Pay: GHS 3345.00

Sales Total: GHS 10900.00

Name: Marry Quansah | Staff ID: EMP604 | Role: Intern | Pay: GHS 1200.00

Fixed Monthly Stipend: GHS 1200.00

Total Payroll: GHS 13945.00



BONUS CALCULATIONS

Default 10% Bonus for Abigail: GHS 390.00

Custom 15% Bonus for Abigail: GHS 585.00



EXPLANATION

The Employee class serves as the parent class. HourlyEmployee, CommissionEmployee and Intern extend it and provide their own implementations of methods such as calculatePay().The Payroll class uses an array of Employee objects to process different employee types.



ABSTRACTION

The program demonstrates abstraction using an abstract class called Notification and an interface called Schedulable.

STUDENT NOTIFICATION SERVICE

Channel: SMS | Recipient: 0595111222 | Message: Hello everyone, just a quick r... | Cost: GHS 0.10

Channel: Email | Recipient: bennin45@gmail.com | Message: Your faculty registration has ... | Cost: GHS 0.00

Channel: Push Notification | Recipient: tok\_student2026 | Message: Your department has uploaded n... | Cost: GHS 0.00

Failed: Invalid recipient



Total Notification Cost: GHS 0.10



SCHEDULING NOTIFICATIONS

SMS scheduled for 2026-12-23 10:30

Email scheduled for 2026-12-23 10:30



Process finished with exit code 0



EXPLANATION

The abstract Notification class provides common properties and methods for different notification types. Its subclasses implement the required methods according to their notification channels.The Schedulable interface defines a scheduling capability that is implemented by SMS and email notifications.



ANSWERS TO THEORETICAL QUESTIONS

Question 1: Encapsulation

1\. Why is there no setBalance() method?

To prevent other classes from changing the balance directly. All changes must go through methods that validate transactions.



2\. Why is there no getPin() method?

To protect the user's PIN from being exposed to other classes and maintain wallet security.



3\. What could happen if the balance field were public?

Other classes could change the balance without following transaction rules, which could lead to incorrect balances and unauthorized transactions.





QUESTION 2 INEHERITANCE

1\.  class hierarchy.

&#x20;                Vehicle

&#x20;               /   |    \\

&#x20;              /    |     \\

&#x20;         Trotro   Taxi   IntercityBus

&#x20;                             |

&#x20;                           VipBus

2\. What happens when a final method is overridden?

Java produces a compilation error when a subclass attempts to override a final method inherited from its parent class.



In this assignment, getRegistrationNumber() in Vehicle is declared as final. Therefore, subclasses such as Taxi cannot override it. The final keyword prevents subclasses from changing that method's implementation.

Question 3: Polymorphism



1\. Explain compile-time polymorphism in your program.

Compile-time polymorphism is demonstrated through method overloading in the Payroll class.



The calculateBonus() method has two versions:

\- calculateBonus(Employee employee)

\- calculateBonus(Employee employee, double percent)

The compiler determines which method to execute based on the number and types of arguments supplied.



2\. Explain runtime polymorphism in your program.

Runtime polymorphism is demonstrated through method overriding.

The subclasses HourlyEmployee, CommissionEmployee and Intern override methods inherited from Employee, including calculatePay() and getRole().

When an Employee reference points to an object of one of these subclasses, Java executes the overridden method belonging to the actual object at runtime.

This allows the payroll system to process different employee types using a common parent-class reference.



Question 4: Abstraction

1\. What happens if you try to instantiate the Notification class directly?

Java produces a compilation error because Notification is an abstract class. Abstract classes cannot be instantiated directly. Instead, objects must be created from concrete subclasses that implement the required abstract methods.



2\. Why is Notification an abstract class and Schedulable an interface?

Notification is an abstract class because SMS, email and push notifications share common properties and behavior, such as recipient information, message content and sending functionality. It provides a common foundation for its subclasses.

Schedulable is an interface because scheduling is a capability that can be implemented by notification types that support it. In this program, SMS and email notifications implement the interface, while push notifications do not.



AI TOOL USAGE STATEMENT



I used AI tools (ChatGPT and Claude) as learning and debugging assistants while working on this assignment. They helped me identify and correct programming errors, and understand why certain errors occurred.

