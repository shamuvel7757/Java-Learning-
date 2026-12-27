import java.util.*;

// - Deposit money.

// - Withdraw money.

// - Validate PIN.

// - Display transaction results.

// Concepts: if-else, switch, while, break.

public class AtmSimulator {
   public static void main(String[] args) throws java.lang.Exception {
      Scanner sc = new Scanner(System.in);

      final int CORRECT_PIN = 1234;
      double balance = 5000.00;
      int attempts = 0;
      final int MAX_ATTEMPT = 3;
      boolean isAuthenticate = false;

      while (attempts < MAX_ATTEMPT) {

         System.out.println("Enter your ATM Pin: ");
         int enteredPin = sc.nextInt();

         if (enteredPin == CORRECT_PIN) {
            isAuthenticate = true;
            System.out.println("Login Succesfull...");
            break;
         } else {
            attempts++;
            int remainingAttempts = MAX_ATTEMPT - attempts;

            if (remainingAttempts > 0) {
               System.out.println("Incorrect Pin, Remaining Attemts: " + remainingAttempts);
            } else {
               System.out.println("payment failed due to invalid Pin");
            }
         }
      }

      if (!isAuthenticate) {
         System.out.println("Transation failed due to Incorrect Password");
         sc.close();
         return;
      }

      // Main ATM Menu

      boolean running = true;

      while (running) {
         System.out.println("Main Menu");
         System.out.println("1. Check Balance");
         System.out.println("2. Deposit Money");
         System.out.println("3. Withdraw Money");
         System.out.println("4. Exit");
         System.out.println("Choose an Option between 1 to 4");

         int choice = sc.nextInt();

         switch (choice) {
            case 1:
               System.out.printf("Current Balance : Rs.%.2f%n", balance);
               break;

            case 2:
               System.out.printf("Enter the amount you want to Deposit : Rs.");

               double depositAmount = sc.nextDouble();

               if (depositAmount > 0) {
                  balance += depositAmount;
                  System.out.println("Succesfully Deposited Amount: " + depositAmount);
                  System.out.println("Updated Balance : " + balance);
               } else {
                  System.out.println("Please Enter Valid Amount for Deposit");
               }

               break;

            case 3:
               System.out.println("Enter the Amount you want to Withdraw");

               int withdrawAmount = sc.nextInt();

               if (withdrawAmount > balance) {
                  System.out.println("Insufficient Balance");
               } else if (withdrawAmount < 0) {
                  System.out.println("Entered Amount must be greater than zero");
               } else {
                  balance = balance - withdrawAmount;

                  System.out.println("Please wait and collect the Cash: " + withdrawAmount);
                  System.out.println("Updated Balance" + balance);
               }

               break;

            case 4:
               System.out.println("Thanks for using ATM, Visit Again");
               running = false;
               break;

            default:
               System.out.println("Please select Options between 1 to 4");
               break;
         }

      }
      sc.close();
   }
}