import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== EB BILL CREATION SYSTEM =====");
    

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        if (name.trim().isEmpty()) {
            System.out.println("Customer Name cannot be empty!");
            return;
        }

        System.out.print("Enter Consumer Number: ");
        String consumerNo = sc.nextLine();
        if (consumerNo.trim().isEmpty()) {
            System.out.println("Consumer Number cannot be empty!");
            return;
        }
        if (!consumerNo.matches("[0-9]+")) {
           System.out.println("Invalid Consumer Number! Enter numbers only.");
           return;
        }

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        double billAmount = 0;
        if (units < 0) {
            System.out.println("Invalid Units! Please enter a valid number.");
            return;
        }

        if (units <= 100) {
            billAmount = 0;
        } 
        else if (units <= 200) {
            billAmount = (units - 100) * 2;
        } 
        else {
            billAmount = (100 * 2) + (units - 200) * 3;
        }

        System.out.println("\n================================");
        System.out.println("          EB BILL RECEIPT");
        System.out.println("================================");
        System.out.println("Bill Date       : " + LocalDate.now());
        System.out.println("Customer Name   : " + name);
        System.out.println("Consumer Number : " + consumerNo);
        System.out.println("Units Consumed  : " + units);
        System.out.println("--------------------------------");
        System.out.printf("Total Bill      : Rs.%.2f%n", billAmount);
        System.out.println("================================");
        System.out.println("       Thank You!");

        sc.close();
    }
}