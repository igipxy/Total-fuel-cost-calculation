import java.util.Scanner;

public class FuelCostCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input distance (x km)
        System.out.print("Enter the distance from Malang to Surabaya (km): ");
        double distance = scanner.nextDouble();

        // Calculate fuel consumption (1 liter per 2 km)
        double fuelEfficiency = 2.0; // km per liter
        double fuelConsumption = distance / fuelEfficiency;

        // Calculate total fuel cost (Rp 10,000 per liter)
        double fuelPricePerLiter = 10000.0;
        double totalFuelCost = fuelConsumption * fuelPricePerLiter;

        // Output the result
        System.out.printf("The total fuel cost is Rp %.2f\n", totalFuelCost);

        scanner.close();
    }
}