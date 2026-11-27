# Simple Calculator (Java Swing)

CIE-2 Activity-6 | OOP GUI Application

## Description
A basic calculator built with Java Swing that performs addition, subtraction, multiplication and division with decimal support.

## OOP Concepts Used
- **Encapsulation:** `Calculator` class holds the arithmetic logic; the GUI only calls it.
- **Inheritance:** `Main` extends `JFrame`.
- **Interface:** `Main` implements `ActionListener` to handle button clicks.
- **Exception handling:** division by zero throws `ArithmeticException`, shown in an error dialog.

## How to Run
```
javac Main.java
java Main
```
Requires JDK 8 or higher.

## Usage
Click digits, choose an operator (+ - * /), enter the second number and press `=`. Press `C` to clear.
