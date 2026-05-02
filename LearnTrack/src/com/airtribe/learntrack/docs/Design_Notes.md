# Java Design Choice: why ArrayList is used

## Dynamic Resizing

* **Array:** Has a **fixed size**. Once initialized, it cannot grow or shrink. To "resize" an array, you must manually
  create a new one and copy elements.
* **ArrayList:** Has a **dynamic size**. It starts with an initial capacity and automatically grows (usually by 50%)
  whenever you add more elements than it currently holds.

## Built-in Functionality (The Collections API)

`ArrayList` is part of the Java Collections Framework, providing a rich set of methods that arrays lack:

* **`add()` / `remove()`**: Easily insert or delete elements at any position.
* **`contains()`**: Quickly check if an element exists without writing a manual loop.
* **`indexOf()`**: Find the position of a specific object.
* **`clear()`**: Empty the entire list with a single command.

## Flexibility with Generics

`ArrayList` uses **Generics**, allowing for type-safe operations:

Understanding Static Members in Java

In Java, the `static` keyword is a non-access modifier used to indicate that a particular member (field or method)
belongs to the **class itself**, rather than to specific **instances (objects)** of that class.

---

## Utility Access (No Object Required)

Static methods here used to call logic without the overhead of creating an object.

---

## Static Variables (Class Variables)

Used for constants or shared data.

* **Menuoptions:** to show menu options
* **Counters:** To generate the studentIdcounter, courseidcounter and enrollment id counters.

---

## Inheritance : Project Implementation

Inheritance is a fundamental concept in Object-Oriented Programming (OOP) that allows one class (the **subclass** or *
*child**) to acquire the properties and behaviors (fields and methods) of another class (the **superclass** or **parent
**).

In this project, inheritance is used to promote **code reusability** and establish a "is-a" relationship between
entities.

---

## 1. Why Inheritance was used in this Project

### A. Reducing Code Duplication

Person class is a Parent to the Student class to reuse the behaviours (email, firstName, lastName etc.,) of parent,
instead of duplication

### B. Method Overriding (Polymorphism)

getDisplayName() method of Person class overridden in Student class

### Parent Class: `Person.java`

```java
public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private String email;

  
    public void getDisplayName() {
        System.out.println("this is the displayName of person: " + firstName + " " + lastName);
    }
}

