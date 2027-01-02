import java.util.Arrays;
import java.util.Scanner;

public class SalesAnalyticsSystem {

    //Calculate the Total Revenue for Entire month
    public static double calculateMonthlyRevenue(double[] sales) {
        double monthlyTotal = 0;
        for(double sale : sales) {
            monthlyTotal += sale;
        }

        return monthlyTotal;
    }


    //calculate Weekly Sale Revenue
    public static void calculateWeeklyRevenue(double[] sales) {
        int week = 1;
        
        for (int i=0; i < sales.length; i += 7) {
            double weeklyTotal = 0;
            int endDay = Math.min(i + 7, sales.length);
            for(int j = i; j < endDay; j++) {
                weeklyTotal += sales[j];
            }
            System.out.printf("Week %d (Days %d-%d): ₹%.2f%n", week, (i + 1), endDay, weeklyTotal);
            week++;
        }
    }

    // Returning 0 base Index of the day with Highest Sales 
    public static int findBestDaySaleIndex(double[] sales) {
        int bestindex = 0;
        
        for (int i = 0; i < sales.length; i++) {
            if(sales[i] > sales[bestindex]) {
                bestindex = i;
            }
        }
        return bestindex;
    }

    //Counting Best sales day above the given target 
    public static int countDayAboveTarget(double[] sales, double target) {

        int count = 0;

        for (int i = 0; i < sales.length; i++) {
            if(sales[i] > target) {
                count++;
            }            
        }
        return count; 
    }

    //Display sales in descending order.
    public static void displaySalesDecending(double[] sales) {
        double[] sorted = Arrays.copyOf(sales, sales.length);
        Arrays.sort(sorted);

        for(int i = 0; i < sales.length; i++) {
            System.out.println(sorted[i]);
        }
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Using a 30 days as a standard month (can be adjusted to 30 or 31 or 28).
        final int DAYS_IN_MONTH = 30;
        double[] dailySales = new double[DAYS_IN_MONTH];

        System.out.println("=== Sales Analyatics System ===");
        System.out.println("1. Enter Daily Sales Manually");
        System.out.println("2. Use Sample data for quick testing");
        System.out.println("Choose an Options (1 or 2): ");

        int choice = sc.nextInt();

        // Requirements:

        // - Store daily sales for a month.

        if (choice == 1) {
            for (int i = 0; i < DAYS_IN_MONTH; i++) {
                System.out.print("Enter sales for Day " + (i + 1) + ": ");
                dailySales[i] = sc.nextDouble();
            }
        }
        else {
            dailySales = new double[] {
                1200, 1500, 980, 2100, 1750, 3200, 2800,
                1400, 1650, 1100, 1900, 2300, 3500, 2950,
                1300, 1250, 1600, 1850, 2200, 4100, 3100,
                1550, 1450, 1700, 2000, 2400, 3600, 3300,
                1800, 2500
            };
            System.out.println("\n Loaded Sample Sales data for 30 Days.");
        }

 
        // - Calculate weekly and monthly revenue.
        System.out.println("\n--- Revenue Report ---");

        calculateWeeklyRevenue(dailySales);

        double monthlyRevenue = calculateMonthlyRevenue(dailySales);
        System.out.println("Total Monthly Revenue: ₹%.2f%n" + monthlyRevenue);

 
        // - Find the best sales day.
        System.out.println("\n--- Best Sales on days ---");

        int bestDayIndex = findBestDaySaleIndex(dailySales);
        System.out.println("\nBest Sales Day: Day %d (Rs%.2f)%n" + (bestDayIndex + 1) + dailySales[bestDayIndex]);


        // - Count days above a target.
        System.out.println("Enter the Target for Daily Sale amount to Check: ");
        double target = sc.nextDouble();
        
        System.out.println("\n--- Number of Days Above the Target ---");

        
        int dayAboveTarget = countDayAboveTarget(dailySales, target);
        System.out.println("Days Above the Target (₹" + target + "): " + dayAboveTarget + " out of " + DAYS_IN_MONTH);

 
        // - Display sales in descending order.
        System.out.println("\n--- Daily Sales (Decending Order) ---");
        displaySalesDecending(dailySales);

        sc.close();
    }
}