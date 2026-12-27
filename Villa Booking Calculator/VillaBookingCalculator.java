import java.util.*;

public class VillaBookingCalculator {

    public static int calculateTotal(int villaPrice, int numberOfNights) {
        return villaPrice * numberOfNights;
    }

    public static int calculateDiscount(int total) {
        if (total >= 20000) {
            return total * (10/100);
        }

        return 0;
    }

    public static int calculateFinalAmount(int total, int discount) {
        return total - discount;
    }

    static void printBooking(String customer, double total, double discount, double finalAmount) {
        System.out.println("----- BOOKING SUMMARY -----");
        System.out.println("Customer: " + customer);
        System.out.println("Total: ₹" + total);
        System.out.println("Discount: ₹" + discount);
        System.out.println("Final amount: ₹" + finalAmount);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int villaPrice = 5000;

        System.out.println("Please Enter Your Name : ");
        String customerName = sc.next();

        System.out.println("How many Night Do you want to Stay...");
        int numberOfNights = sc.nextInt();

        System.out.println("We have a 2BHK villa Available Rent will be : " + villaPrice + "/- per night");

        int total = calculateTotal(villaPrice, numberOfNights);

        int discount = calculateDiscount(total);

        int finalAmount = calculateFinalAmount(total, discount);

        printBooking(customerName, total, discount, finalAmount);

    }
}
