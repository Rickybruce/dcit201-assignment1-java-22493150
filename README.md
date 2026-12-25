# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Name:** Ricky Bruce Amissah  
**Student ID:** 22493150  
**Repository:** https://github.com/Rickybruce/dcit201-assignment1-java-22493150

---

## How to Run

Each question compiles and runs on its own (Java 16+ is needed for `instanceof` pattern matching). From the repository root:

```bash
# Question 1
cd q1-encapsulation
javac *.java
java WalletTest

# Question 2
cd q2-inheritance
javac *.java
java VehicleTest

# Question 3
cd q3-polymorphism
javac *.java
java PayrollTest

# Question 4
cd q4-abstraction
javac *.java
java NotificationTest
```

(Run `cd ..` to return to the repository root before moving to the next question.)

---

## Question 1: Encapsulation

### Output

```text
Amount of 30000.0 deposited successfully
Current balance is 30000.0
Invalid deposit amount
Withdrawal Unsuccessfully, verify amount and pin
Withdrawal successful current balance 29600.0
Withdrawal successful current balance 26600.0
Amount of 3000.0 deposited successfully
Current balance is 3000.0
Withdrawal Unsuccessfully, verify amount and pin
Daily limit reached
Withdrawal Unsuccessfully, verify amount and pin
PIN changed: true
Invalid PIN change: false
Error Message: Phone number must be 10 digits starting with 0
Ricky Bruce Amissah (050****191): GHS 26600.00
Shanyce Tersiki (020****804): GHS 3000.00
```

### Why There Is No `setBalance()` and No `getPin()`

The absence of setBalance() and getPin() methods is intended to protect the wallet's data through encapsulation. The balance should only be modified through authorized transaction methods, such as deposit(), withdraw(), and transfer(), which ensure that all necessary validation rules are followed. The PIN should never be readable from outside the class; it is only checked inside withdraw(), transfer() and changePin(), so no other class can learn it.

If the balance were public, other classes could directly access and manipulate it without following these rules. This could result in unauthorized changes, incorrect balances, and loss of data integrity. Therefore, keeping the balance private ensures that it remains secure and that all modifications are properly controlled.

---

## Question 2: Inheritance

### Output

```text
Reg: 101 | Capacity: 20 | Route: Kasoa
Fare for 20 km: GHS 41.30
Reg: 102 | Capacity: 4 | Has an Air condition: true
Fare for 20 km: GHS 96.00
Reg: 103 | Capacity: 8 | Company: Benz
Fare for 20 km: GHS 110.99
Reg: 105 | Capacity: 2 | Company: Cadilac | Has a Wifi: false
Fare for 20 km: GHS 195.00
```

### Class Hierarchy

![img.png](img.png)

### Overriding `getRegistrationNumber()` in `Taxi`

**Compiler Error:**

```text
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

**Explanation:** This is because the parent function is declared as final, meaning it cannot be overridden. Overriding it would change its implementation, which breaks the rules of final methods.

---

## Question 3: Polymorphism

### Output

```text
Staff ID: S001 | Name: James Duah | Role: Salaried | Pay: 4000.0
Staff ID: S002 | Name: Bright Amissah | Role: Hourly | Pay: 12000.0
Staff ID: S003 | Name: Ricky Bruce | Role: Commission | Pay: 2930.0
Staff ID: S004 | Name: Ruth Amissah | Role: Intern | Pay: 1200.0
Total Payroll: GHS 20130.00
Default bonus for Mr. Bright: 1200.0
20% bonus for Mr. Bright: 2400.0
James Duah is on a fixed amount.
Bright Amissah worked 150.0 hours.
Ricky Bruce sold GHS 6000.00.
Ruth Amissah is on a fixed amount.
```

### Compile-Time Polymorphism

1. `calculateBonus(Employee e)` (calculates the default 10% bonus)
2. `calculateBonus(Employee e, double percent)` (calculates a custom percentage bonus)

### Run-Time Polymorphism

1. `calculatePay()` overridden in `HourlyEmployee` and `CommissionEmployee`
2. `getRole()` overridden in `HourlyEmployee`, `CommissionEmployee`, and `Intern`
3. Calling `e.calculatePay()` inside `Payroll.totalPayroll(Employee[] staff)`
4. Calling `getRole()` and `calculatePay()` inside `Employee`'s `toString()` method

### Why Each Employee Prints the Correct Role in an `Employee[]` Array

Even though the array's declared type is `Employee[]` (the reference type), each slot actually holds a specific subclass object in memory (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`).

Because Java uses **dynamic method dispatch** at runtime, when `toString()` calls `getRole()` and `calculatePay()`, the JVM checks the **actual object** stored in that slot rather than the `Employee` reference type. As a result:

* An `Intern` object runs `Intern.getRole()` (`"Intern"`)
* A `CommissionEmployee` object runs `CommissionEmployee.getRole()` (`"Commission"`)
* An `HourlyEmployee` object runs `HourlyEmployee.getRole()` (`"Hourly"`)

This happens automatically even though the loop treats every element as an `Employee`.

---

## Question 4: Abstraction

### Output

```text
Added Successfully
Added Successfully
Added Successfully
Added Successfully
Added Successfully
Channel: SMS | Recipient: 0538123863 | Message: Hey, how you doing.It has been... | Cost: GHS 0.05
Channel: Email | Recipient: rickybruce@gmail.com | Message: Broo, What is going on at your... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_abc123456789 | Message: New grade posted on Sakai for ... | Cost: GHS 0.00
Channel: SMS | Recipient: 0509876543 | Message: Important notice from the Depa... | Cost: GHS 0.10
Message failure: invalid recipient
Total Cost (valid notifications only): GHS 0.15
SMS to 0538123863 scheduled for 2026-12-28 09:00
Email to rickybruce@gmail.com scheduled for 2026-12-28 09:00
SMS to 0509876543 scheduled for 2026-12-28 09:00
```

### Attempting to Instantiate `Notification`

**Compiler Error:**

```text
'Notification' is abstract; cannot be instantiated
```

**Explanation:** When a class is declared `abstract`, it is intentionally incomplete—it defines a shared blueprint with abstract methods (`getChannel()`, `isValidRecipient()`, and `getCost()`) that have no implementation. Because of this, Java does not allow you to create objects directly from it using `new Notification(...)`. It can only be extended by concrete subclasses (`SmsNotification`, `EmailNotification`, and `PushNotification`) that provide implementations for all of its abstract methods.

### Why `Notification` Is an Abstract Class and `Schedulable` Is an Interface

* **`Notification` (Abstract Class):** Defines what a notification **is** and shares common state and behavior among all its subclasses. It holds instance fields (`recipient` and `message`), a constructor, getters, and a concrete `final` method (`send()`), alongside its abstract methods. An interface cannot hold instance fields or a constructor.
* **`Schedulable` (Interface):** Defines an optional capability—what a class **can do**—rather than what it is. It contains only the abstract method `schedule(String dateTime)` and no instance state. Making it an interface allows `SmsNotification` and `EmailNotification` to implement scheduling while `PushNotification` (which is not schedulable) leaves it out.

---

## AI Tool Usage Statement

I used an AI tool (Claude) during this assignment to:

* research Java syntax I didn't know;
* explain logic I had trouble implementing and more effective methods for accomplishing tasks;
* help format my `README.md`, including adding the "How to Run" section and the program output blocks; and
* review my finished code against the assignment requirements and suggest small fixes, which I checked and understand: rounding the SMS cost up with `Math.ceil`, making `RATE_PER_KM` `static final`, making fields `private`/`final`, using a `Vehicle[]` array in `VehicleTest`, using `List<Notification>` in `NotificationService`, and correcting typos.
