# Counter Challenge - Exception Handling Practice

A Java program designed to practice exception handling and control flow concepts. This project demonstrates proper input validation, custom exceptions, and user interaction through a simple counting application.

## 📋 Project Overview

This program prompts the user to enter two integers and performs a counting operation from the first number to the second. It includes comprehensive error handling for invalid inputs and incorrect parameter values.

## 🎯 Learning Objectives

- **Exception Handling**: Practice with try-catch blocks and custom exceptions
- **Input Validation**: Handle invalid user inputs gracefully
- **Control Flow**: Implement loops and conditional logic
- **User Interaction**: Create a user-friendly console interface

## 🔧 Features

- **Input Validation**: Ensures only valid integers are accepted
- **Parameter Validation**: Checks that the first number is smaller than the second
- **Custom Exception**: Uses `IncorrectParamsException` for business logic validation
- **User-Friendly Error Messages**: Clear feedback for different error scenarios
- **Retry Logic**: Allows users to re-enter values after errors

## 🚀 How It Works

1. **Input Phase**: User enters two integers
2. **Validation**: Program validates input format and business rules
3. **Processing**: If valid, performs counting operation
4. **Output**: Displays numbered count from 1 to (secondNumber - firstNumber)
5. **Error Handling**: If invalid, shows appropriate error message and asks for retry

## 💻 Usage

```bash
# Compile the program
javac src/*.java

# Run the program
java -cp src Counter
```

### Example Execution

```
Type in the first number: 5
Type in the second number: 10
Printing number 1
Printing number 2
Printing number 3
Printing number 4
Printing number 5
```

### Error Scenarios

**Invalid Input (Non-integer):**
```
Type in the first number: abc
Invalid input. Please enter an integer.
```

**Incorrect Parameters (First > Second):**
```
Type in the first number: 10
Type in the second number: 5
Error: the first number must be lower than the second.
```

## 📁 Project Structure

```
counter-dio-challenge/
├── src/
│   ├── Counter.java              # Main program logic
│   └── IncorrectParamsException.java  # Custom exception class
├── bin/                          # Compiled classes (generated)
├── lib/                          # Dependencies (if any)
└── README.md                     # This documentation
```

## 🛠️ Technical Implementation

### Exception Types Handled

- **`InputMismatchException`**: When user enters non-integer values
- **`IncorrectParamsException`**: When first parameter > second parameter

### Key Methods

- **`main()`**: Program entry point with input/validation loop
- **`count()`**: Performs the counting operation
- **`checkParams()`**: Validates business rules and throws custom exception

## 📚 Concepts Demonstrated

- **Try-Catch Blocks**: Multiple exception handling
- **Custom Exceptions**: Creating and throwing business-specific exceptions
- **Input Validation**: Scanner usage with error recovery
- **Loop Control**: Do-while loop for retry logic
- **Method Organization**: Separation of concerns

## 🔧 Requirements

- Java 8 or higher
- No external dependencies required

## 🎓 Educational Value

This project is perfect for beginners learning:
- Exception handling fundamentals
- Input validation techniques
- Custom exception creation
- Clean code organization
- User experience in console applications

## 🤝 Contributing

Feel free to fork this repository and submit pull requests for improvements or additional features.

## 📄 License

This project is for educational purposes as part of DIO (Digital Innovation One) coursework.
