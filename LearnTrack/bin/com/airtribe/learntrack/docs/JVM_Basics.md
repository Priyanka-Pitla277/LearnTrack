# ☕ JVM Basics

## 1. JDK, JRE, and JVM

These three components form the backbone of Java development and execution.

* **JVM (Java Virtual Machine)**: The engine that actually runs the Java bytecode. It is platform-dependent (different
  versions exist for Windows, Mac, and Linux) but allows the code to behave the same way on all of them.
* **JRE (Java Runtime Environment)**: A package that includes the JVM plus the standard libraries
  needed to *run* Java programs.
* **JDK (Java Development Kit)**: The full toolkit for developers. It includes the JRE plus development tools like the
  compiler (`javac`) and debugger.

## 2. What is Bytecode?

When you compile your Java source code (`.java`), it is not converted directly into machine code that your CPU
understands. Instead, it is converted into **Bytecode** (`.class` files).

Bytecode is an intermediate language that is highly optimized and designed to be executed by the JVM. It acts as a
bridge between your high-level code and the hardware.

## 3. "Write Once, Run Anywhere"

"Write Once, Run Anywhere" is the term used for Java’s platform independence. It means that a developer can create a
Java program on a Windows machine, compile it into bytecode, and then move that exact same bytecode to a Linux server or
a Mac laptop. As long as the target device has a JVM installed, the program will run without needing to be rewritten or
recompiled for that specific operating system.

This is possible because the JVM acts as a buffer. While the JVM itself is specific to the OS, it provides a consistent
environment for the bytecode. This revolutionized software development by removing the need to create different versions
of the same application for different types of computers.