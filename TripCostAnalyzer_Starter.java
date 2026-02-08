/* 
 * Exercise 1 – Trip Cost & Fuel Analyzer
 * Focus: variables, primitive types, operators, input, if/else, formatted output
 * Compile/Run: javac TripCostAnalyzer_Starter.java
 *              java TripCostAnalyzer_Starter
 */
import java.util.Scanner;

public class TripCostAnalyzer_Starter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // TODO 1: Named constants for validation thresholds
        // Using final double to define minimum acceptable values that won't change
        final double MIN_MPG = 1.0;        // Minimum realistic fuel efficiency
        final double MIN_DISTANCE = 0.01;  // Minimum distance to avoid division by zero
        final double MIN_PRICE = 0.0;      // Gas price can be zero (free gas scenarios)
        
        System.out.println("=== Trip Cost & Fuel Analyzer ===");
        
        // TODO 2: Read inputs
        // Using double for distance, mpg, and price because they can have decimal values
        // Using int for passengers because you can't have fractional people
        System.out.print("Distance (miles): ");
        double distance = input.nextDouble();
        
        System.out.print("Fuel efficiency (mpg): ");
        double mpg = input.nextDouble();
        
        System.out.print("Gas price per gallon ($): ");
        double pricePerGallon = input.nextDouble();
        
        System.out.print("Passengers (whole number): ");
        int passengers = input.nextInt();
        
        // TODO 3: Validate inputs using if/else
        // Checking each input against logical constraints to prevent invalid calculations
        if (distance <= 0) {
            System.out.println("Error: Distance must be greater than 0.");
            return;
        }
        
        if (mpg <= 0) {
            System.out.println("Error: Fuel efficiency (mpg) must be greater than 0.");
            return;
        }
        
        if (pricePerGallon < 0) {
            System.out.println("Error: Gas price cannot be negative.");
            return;
        }
        
        if (passengers < 0) {
            System.out.println("Error: Number of passengers cannot be negative.");
            return;
        }
        
        // TODO 4: Compute gallonsNeeded, totalCost, costPerMile
        // Using double for all calculations to maintain precision with decimal values
        // Division operator (/) is used because we're dividing quantities
        double gallonsNeeded = distance / mpg;  // Miles divided by miles-per-gallon gives gallons
        
        // Multiplication operator (*) combines gallons with price per gallon
        double totalCost = gallonsNeeded * pricePerGallon;
        
        // Division gives us the cost efficiency metric
        double costPerMile = totalCost / distance;
        
        // TODO 5: If passengers > 0, compute costPerPassenger
        // Using double to allow for precise cost splitting among passengers
        // We only calculate this if there are passengers to avoid division by zero
        double costPerPassenger = 0.0;
        if (passengers > 0) {
            costPerPassenger = totalCost / passengers;  // Splits total cost evenly
        }
        
        // TODO 6: Print results using printf (2 decimals)
        // Using printf with %.2f format specifier to display exactly 2 decimal places
        // This makes financial values readable and standardized
        System.out.println("\n--- Results ---");
        System.out.printf("Gallons needed: %.2f%n", gallonsNeeded);
        System.out.printf("Total fuel cost: $%.2f%n", totalCost);
        System.out.printf("Cost per mile: $%.2f%n", costPerMile);
        
        // Only display cost per passenger if there are passengers
        if (passengers > 0) {
            System.out.printf("Cost per passenger: $%.2f%n", costPerPassenger);
        }
        
        /* TODO 7: Data Type Choices Explanation
         * 
         * - double for distance, mpg, pricePerGallon: These values often include decimals
         *   (e.g., 125.5 miles, 32.8 mpg, $3.45/gallon) and require precision for accurate
         *   financial calculations. Double provides ~15 decimal digits of precision.
         * 
         * - int for passengers: Represents whole people. You cannot have 2.5 passengers,
         *   so an integer type is appropriate and prevents illogical fractional values.
         * 
         * - double for all calculated values: Maintains precision through multiple arithmetic
         *   operations. Using int would cause truncation and loss of cents in money calculations.
         * 
         * - final double for constants: The 'final' keyword prevents accidental modification
         *   of threshold values, and double allows for decimal thresholds if needed.
         * 
         * Formulas:
         * - gallonsNeeded = distance / mpg: Basic unit conversion (miles ÷ miles/gallon = gallons)
         * - totalCost = gallonsNeeded * pricePerGallon: Cost calculation (quantity × unit price)
         * - costPerMile = totalCost / distance: Efficiency metric (total ÷ distance = per-unit cost)
         * - costPerPassenger = totalCost / passengers: Equal cost splitting among travelers
         */
        
        input.close();
    }
}
