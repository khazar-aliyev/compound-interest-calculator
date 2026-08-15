# Console Compound Interest Calculator

A Java CLI application that calculates the future value of an investment using the compound interest formula. It processes principal amount, interest rate, compounding frequency, and duration to provide precise financial projections.

## Features
* **Custom Investment Input**: Accepts principal amount, interest rate (%), annual compounding frequency, and period in years.
* **Accurate Financial Formula**: Uses `Math.pow()` for exact compound interest calculation.
* **Formatted Output**: Displays duration and total accumulated amount rounded to two decimal places using `System.out.printf`.

## Tech Stack
* **Language**: Java
* **Libraries**: `java.util.Scanner`, `java.lang.Math`

## How to Run

1. Clone the repository:
git clone git@github.com:khazar-aliyev/java-compound-interest.git

2. Navigate to the project directory:
cd java-compound-interest

3. Compile and run:
javac src/Khazar.java
java -cp src Khazar
