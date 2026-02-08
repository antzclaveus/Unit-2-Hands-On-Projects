/* 
 * Exercise 2 – Paycheck & Overtime Calculator
 * Focus: variables, primitive types, operators, input, if/else, formatted output
 * Compile/Run: javac PaycheckOvertime_Starter.java
 *              java PaycheckOvertime_Starter
 */
import java.util.Scanner;

public class PaycheckOvertime_Starter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Named constants as required
        // Using final to ensure these standard values cannot be changed during execution
        final double OVERTIME_THRESHOLD = 40.0;  // Hours before overtime kicks in
        final double OVERTIME_MULTIPLIER = 1.5;  // Time-and-a-half for overtime
        final double PERCENT_DIVISOR = 100.0;    // For converting percentage to decimal
        
        System.out.println("=== Paycheck & Overtime Calculator ===");
        
        // Reading user inputs
        // String for employee name - stores text data that can include spaces
        System.out.print("Employee name: ");
        String employeeName = input.nextLine();
        
        // double for hours worked - allows for partial hours like 40.5
        System.out.print("Hours worked: ");
        double hoursWorked = input.nextDouble();
        
        // double for hourly rate - allows for cents in the wage (e.g., $15.75/hour)
        System.out.print("Hourly rate ($): ");
        double hourlyRate = input.nextDouble();
        
        // int for retirement percentage - typically whole numbers like 5 for 5%
        // Avoids floating-point precision issues with percentage inputs
        System.out.print("Retirement contribution percentage (e.g., 5 for 5%): ");
        int retirementPercent = input.nextInt();
        
        // char for yes/no answer - single character is efficient for binary choices
        System.out.print("Print detailed pay stub? (Y/N): ");
        char printDetailed = input.next().toUpperCase().charAt(0);
        
        // Input validation using if/else statements
        // Ensures all calculations are performed on valid, logical data
        if (hoursWorked < 0) {
            System.out.println("Error: Hours worked cannot be negative.");
            return;
        }
        
        if (hourlyRate < 0) {
            System.out.println("Error: Hourly rate cannot be negative.");
            return;
        }
        
        if (retirementPercent < 0 || retirementPercent > 100) {
            System.out.println("Error: Retirement percentage must be between 0 and 100.");
            return;
        }
        
        // Calculate regular hours and overtime hours
        // Using Math.min() to get the smaller value (hours worked or 40)
        // Using Math.max() to ensure overtime hours is never negative
        double regularHours = Math.min(hoursWorked, OVERTIME_THRESHOLD);
        double overtimeHours = Math.max(hoursWorked - OVERTIME_THRESHOLD, 0);
        
        // Calculate gross pay
        // Regular pay uses standard rate, overtime uses 1.5x rate
        // Addition operator (+) combines both pay components
        double grossPay = (regularHours * hourlyRate) + 
                         (overtimeHours * hourlyRate * OVERTIME_MULTIPLIER);
        
        // Calculate retirement deduction
        // Type conversion demonstration: dividing int by double (100.0) produces double
        // This converts percentage (5) to decimal (0.05) for calculation
        double retirementDeduction = grossPay * (retirementPercent / PERCENT_DIVISOR);
        
        // Calculate net pay
        // Subtraction operator (-) deducts retirement from gross
        double netPay = grossPay - retirementDeduction;
        
        // Output results using printf for formatted display
        System.out.println("\n========================================");
        System.out.println("         PAY STUB");
        System.out.println("========================================");
        System.out.printf("Employee: %s%n", employeeName);
        System.out.println("----------------------------------------");
        
        // Display detailed breakdown if requested
        if (printDetailed == 'Y') {
            System.out.printf("Regular Hours:      %.2f @ $%.2f/hr%n", regularHours, hourlyRate);
            System.out.printf("Overtime Hours:     %.2f @ $%.2f/hr%n", 
                            overtimeHours, hourlyRate * OVERTIME_MULTIPLIER);
            System.out.println("----------------------------------------");
        }
        
        System.out.printf("Gross Pay:          $%.2f%n", grossPay);
        System.out.printf("Retirement (%d%%):    -$%.2f%n", retirementPercent, retirementDeduction);
        System.out.println("========================================");
        System.out.printf("Net Pay:            $%.2f%n", netPay);
        System.out.println("========================================");
        
        /* Data Type Choices Explanation:
         * 
         * - String for employeeName: Text data type that can store multiple words and special
         *   characters. Names are textual and don't require numeric operations.
         * 
         * - double for hoursWorked and hourlyRate: Allows decimal precision needed for partial
         *   hours (40.5 hours) and cents in wages ($15.75). Financial calculations require
         *   precision beyond whole numbers.
         * 
         * - int for retirementPercent: Retirement contributions are typically whole percentages
         *   (5%, 10%, not 5.7%). Using int avoids floating-point rounding issues and matches
         *   how users think about percentages.
         * 
         * - char for printDetailed: Stores a single character (Y/N). More memory-efficient than
         *   String for simple yes/no flags, and appropriate for single-character input.
         * 
         * - final double for constants: Ensures overtime rules can't be accidentally changed
         *   during program execution. Double type allows for decimal values if needed.
         * 
         * - double for all calculated monetary values: Maintains precision through multiple
         *   arithmetic operations. Prevents truncation that would occur with integer division.
         * 
         * Type Conversion Example:
         * retirementPercent (int) / PERCENT_DIVISOR (double) = double result
         * Java automatically converts the int to double before division, ensuring accurate
         * decimal result (5 / 100.0 = 0.05, not 0 as would happen with integer division).
         * 
         * Formulas and Assumptions:
         * - Regular hours capped at 40, overtime is any hours beyond that
         * - Overtime paid at 1.5x the regular rate (time-and-a-half)
         * - Retirement deduction is a percentage of gross pay (pre-tax calculation assumed)
         * - Net pay = gross pay minus retirement (other deductions like taxes not included)
         */
        
        input.close();
    }
}
