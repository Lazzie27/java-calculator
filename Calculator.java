import java.util.Scanner;


public class Calculator {
    
    
    private int integerResult;      // Stores integer calculation results
    private double decimalResult;   // Stores decimal calculation results
    private String operationType;   // Stores which operation was performed
    
   
    public Calculator() {
        this.integerResult = 0;
        this.decimalResult = 0.0;
        this.operationType = "None";
    }
    
    /**
     * Adds two integers and stores the result
     * @param numberOne - the first integer number
     * @param numberTwo - the second integer number
     */
    public void addIntegers(int numberOne, int numberTwo) {
        // Using 'this' to access instance variable
        this.integerResult = numberOne + numberTwo;
        this.operationType = "Addition (Integer)";
        System.out.println(numberOne + " + " + numberTwo + " = " + this.integerResult);
    }
    
    /**
     * Adds two decimal numbers and stores the result
     * @param numberOne - the first decimal number
     * @param numberTwo - the second decimal number
     */
    public void addDecimals(double numberOne, double numberTwo) {
        this.decimalResult = numberOne + numberTwo;
        this.operationType = "Addition (Decimal)";
        System.out.println(numberOne + " + " + numberTwo + " = " + this.decimalResult);
    }
    
    /**
     * Subtracts two integers and stores the result
     * @param numberOne - the first integer number
     * @param numberTwo - the second integer number
     */
    public void subtractIntegers(int numberOne, int numberTwo) {
        this.integerResult = numberOne - numberTwo;
        this.operationType = "Subtraction (Integer)";
        System.out.println(numberOne + " - " + numberTwo + " = " + this.integerResult);
    }
    
    /**
     * Subtracts two decimal numbers and stores the result
     * @param numberOne - the first decimal number
     * @param numberTwo - the second decimal number
     */
    public void subtractDecimals(double numberOne, double numberTwo) {
        this.decimalResult = numberOne - numberTwo;
        this.operationType = "Subtraction (Decimal)";
        System.out.println(numberOne + " - " + numberTwo + " = " + this.decimalResult);
    }
    
    /**
     * Multiplies two integers and stores the result
     * @param numberOne - the first integer number
     * @param numberTwo - the second integer number
     */
    public void multiplyIntegers(int numberOne, int numberTwo) {
        this.integerResult = numberOne * numberTwo;
        this.operationType = "Multiplication (Integer)";
        System.out.println(numberOne + " * " + numberTwo + " = " + this.integerResult);
    }
    
    /**
     * Multiplies two decimal numbers and stores the result
     * @param numberOne - the first decimal number
     * @param numberTwo - the second decimal number
     */
    public void multiplyDecimals(double numberOne, double numberTwo) {
        this.decimalResult = numberOne * numberTwo;
        this.operationType = "Multiplication (Decimal)";
        System.out.println(numberOne + " * " + numberTwo + " = " + this.decimalResult);
    }
    
    /**
     * Divides two integers and stores the result
     * Note: Integer division may result in loss of decimal places
     * @param numberOne - the first integer number
     * @param numberTwo - the second integer number (divisor)
     */
    public void divideIntegers(int numberOne, int numberTwo) {
        if (numberTwo == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return;
        }
        this.integerResult = numberOne / numberTwo;
        this.operationType = "Division (Integer)";
        System.out.println(numberOne + " / " + numberTwo + " = " + this.integerResult);
    }
    
    /**
     * Divides two decimal numbers and stores the result
     * Decimal division provides more precise results
     * @param numberOne - the first decimal number
     * @param numberTwo - the second decimal number (divisor)
     */
    public void divideDecimals(double numberOne, double numberTwo) {
        if (numberTwo == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return;
        }
        this.decimalResult = numberOne / numberTwo;
        this.operationType = "Division (Decimal)";
        System.out.println(numberOne + " / " + numberTwo + " = " + this.decimalResult);
    }
    
    /**
     * Displays the current state of the calculator
     */
    public void displayStatus() {
        System.out.println("\n--- Calculator Status ---");
        System.out.println("Last Operation: " + this.operationType);
        System.out.println("Integer Result: " + this.integerResult);
        System.out.println("Decimal Result: " + this.decimalResult);
        System.out.println("------------------------\n");
    }
    
    /**
     * Main method - entry point of the program
     * Allows the user to perform calculator operations interactively
     */
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Create a Calculator object - demonstrates object instantiation
        Calculator myCalculator = new Calculator();
        
        System.out.println("====================================");
        System.out.println("   WELCOME TO THE JAVA CALCULATOR   ");
        System.out.println("====================================\n");
        
        // User Input Section
        System.out.println("--- CALCULATOR MENU ---\n");
        
        boolean continueCalculating = true;
        
        while (continueCalculating) {
            try {
                // Get input from user
                System.out.println("Choose an operation:");
                System.out.println("1. Add (Integer)");
                System.out.println("2. Add (Decimal)");
                System.out.println("3. Subtract (Integer)");
                System.out.println("4. Subtract (Decimal)");
                System.out.println("5. Multiply (Integer)");
                System.out.println("6. Multiply (Decimal)");
                System.out.println("7. Divide (Integer)");
                System.out.println("8. Divide (Decimal)");
                System.out.println("9. Exit");
                System.out.print("Enter your choice (1-9): ");
                
                int choice = scanner.nextInt();
                
                if (choice == 9) {
                    continueCalculating = false;
                    System.out.println("\nThank you for using the Calculator. Goodbye!");
                    break;
                }
                
                // Get numbers based on operation type
                if (choice >= 1 && choice <= 8) {
                    // For integer operations
                    if (choice == 1 || choice == 3 || choice == 5 || choice == 7) {
                        System.out.print("Enter first integer: ");
                        int num1 = scanner.nextInt();
                        System.out.print("Enter second integer: ");
                        int num2 = scanner.nextInt();
                        
                        // Perform the selected operation
                        switch (choice) {
                            case 1:
                                myCalculator.addIntegers(num1, num2);
                                break;
                            case 3:
                                myCalculator.subtractIntegers(num1, num2);
                                break;
                            case 5:
                                myCalculator.multiplyIntegers(num1, num2);
                                break;
                            case 7:
                                myCalculator.divideIntegers(num1, num2);
                                break;
                        }
                    }
                    // For decimal operations
                    else {
                        System.out.print("Enter first decimal number: ");
                        double num1 = scanner.nextDouble();
                        System.out.print("Enter second decimal number: ");
                        double num2 = scanner.nextDouble();
                        
                        // Perform the selected operation
                        switch (choice) {
                            case 2:
                                myCalculator.addDecimals(num1, num2);
                                break;
                            case 4:
                                myCalculator.subtractDecimals(num1, num2);
                                break;
                            case 6:
                                myCalculator.multiplyDecimals(num1, num2);
                                break;
                            case 8:
                                myCalculator.divideDecimals(num1, num2);
                                break;
                        }
                    }
                    
                    myCalculator.displayStatus();
                } else {
                    System.out.println("Invalid choice. Please enter a number between 1 and 9.\n");
                }
                
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter valid numbers.\n");
                scanner.nextLine(); // Clear the invalid input from scanner
            }
        }
        

        scanner.close();
    }
}
