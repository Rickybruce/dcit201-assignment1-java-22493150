# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Name:** Ricky Bruce Amissah  
**Student ID:** 22493150  
**Repository:** https://github.com/Rickybruce/dcit201-assignment1-java-22493150

---

## Question 1: Encapsulation

The absence of setBalance() and getBalance() methods is intended to protect the wallet's data through encapsulation. The balance should only be modified through authorized transaction methods, such as deposit(), withdraw(), and transfer(), which ensure that all necessary validation rules are followed.

If the balance were public, other classes could directly access and manipulate it without following these rules. This could result in unauthorized changes, incorrect balances, and loss of data integrity. Therefore, keeping the balance private ensures that it remains secure and that all modifications are properly controlled.

---

## Question 2: Inheritance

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

* research Java syntax I didn't know (such as checking if a string contains only digits);
* explain logic I had trouble implementing and more effective methods for accomplishing tasks; and
* help format my `README.md`.
