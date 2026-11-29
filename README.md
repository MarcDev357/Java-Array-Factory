
# Java Array Factory

## Overview

A Java console application that demonstrates array
manipulation using custom methods, loops, and conditional
statements.

This project was developed for the CSC262 Java Programming
Module 3 assignment at National University.

## Features

- Allows users to determine the array size.
- Accepts integer values through console input.
- Calculates the sum excluding the largest element.
- Identifies the largest and smallest array elements.
- Swaps the largest and smallest elements.
- Displays the original and modified arrays.
- Supports negative numbers and duplicate values.
- Includes Javadoc method documentation.

## Technologies Used

- Java
- GitHub
- GitHub Codespaces
- Visual Studio Code
- Git

## Methods

| Method | Description |
|---|---|
| sumWithoutLargest() | Calculates the sum excluding the largest value using a single loop. |
| swapLargestSmallest() | Locates and swaps the largest and smallest elements. |

## How to Run

Compile the program:

    javac ArrayFactory.java

Run the program:

    java ArrayFactory

Alternatively, pass input through the terminal:

    echo "5 5 12 3 8 20" | java ArrayFactory

## Sample Output

    Array Factory
    Enter the number of elements: 5
    Enter element 1: 5
    Enter element 2: 12
    Enter element 3: 3
    Enter element 4: 8
    Enter element 5: 20
    Original array: 5 12 3 8 20
    Sum without largest: 28
    Array after swapping: 5 12 20 8 3
    Sum without largest after swapping: 28

## Test Results

| Original Array | Swapped Array | Sum Without Largest |
|---|---|---:|
| [5, 12, 3, 8, 20] | [5, 12, 20, 8, 3] | 28 |
| [-8, -3, -12, -5] | [-8, -12, -3, -5] | -25 |
| [10, 5, 10, 3] | [3, 5, 10, 10] | 18 |
| [7] | [7] | 0 |
| [-5, 10, 0, 3, -2] | [10, -5, 0, 3, -2] | -4 |
| [4, 4, 4, 4, 4] | [4, 4, 4, 4, 4] | 16 |
| [4, 4, 4, 4] | [4, 4, 4, 4] | 12 |

All seven test cases passed successfully.

## Concepts Practiced

- Array initialization
- User-defined array sizes
- Array indexing
- Method decomposition
- Method parameters and return values
- Void methods
- For loops
- Conditional statements
- Finding minimum and maximum values
- Swapping values using a temporary variable
- Edge case testing
- Version control

## Author

Marcus Wiggs

Computer Science Student | National University
