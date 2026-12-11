
import java.util.Scanner;
import java.time.LocalDate;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== EB BILL CREATION SYSTEM =====");
            System.out.println("1. Generate New Bill");
            System.out.println("2. View Previous Bills");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
    choice = Integer.parseInt(sc.nextLine());
} catch (NumberFormatException e) {
    System.out.println("Invalid input! Enter 1, 2 or 3 only.");
    choice = 0;
    continue;
}

            switch (choice) {

                case 1:
                    generateBill(sc);
                    break;

                case 2:
                    viewBills();
                    break;

                case 3:
                    System.out.println("Thank you for using EB Bill System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        sc.close();
    }

    public static void generateBill(Scanner sc) {

        System.out.print("How many customers? ");
int count;

try {
    count = Integer.parseInt(sc.nextLine());

    if (count <= 0) {
        System.out.println("Please enter a valid customer count!");
        return;
    }

} catch (NumberFormatException e) {
    System.out.println("Invalid input! Enter numbers only.");
    return;
}

        for (int i = 1; i <= count; i++) {

            String billId = generateBillId();

            System.out.println("\n===== CUSTOMER " + i + " =====");

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Consumer Number: ");
            String consumerNo = sc.nextLine();

            System.out.print("Enter Units Consumed: ");
            String input = sc.nextLine();

            int units;

            if (name.trim().isEmpty()) {
                System.out.println("Customer Name cannot be empty!");
                continue;
            }

            if (consumerNo.trim().isEmpty() ||
                !consumerNo.matches("[0-9]+")) {
                System.out.println("Invalid Consumer Number!");
                continue;
            }

            try {
                units = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Units! Enter numbers only.");
                continue;
            }

            if (units < 0) {
                System.out.println("Invalid Units!");
                continue;
            }

            double billAmount;

            if (units <= 100) {
                billAmount = 0;
            } else if (units <= 200) {
                billAmount = (units - 100) * 2;
            } else {
                billAmount = 200 + (units - 200) * 3;
            }

            String paymentStatus = "UNPAID";

            System.out.println("\nSelect Payment Option:");
            System.out.println("1. Paid");
            System.out.println("2. Unpaid");
            System.out.print("Enter your choice: ");

            String paymentChoice = sc.nextLine();

            if (paymentChoice.equals("1")) {
    paymentStatus = "PAID";
} 
else if (paymentChoice.equals("2")) {
    paymentStatus = "UNPAID";
} 
else {
    System.out.println("Invalid payment choice! Default status: UNPAID");
}
System.out.println("\n");
System.out.println("======================================");
System.out.println("          ELECTRICITY BILL            ");
System.out.println("======================================");
System.out.printf("%-18s : %s%n", "Bill Date", LocalDate.now());
System.out.printf("%-18s : %s%n", "Bill ID", billId);
System.out.println("--------------------------------------");
System.out.printf("%-18s : %s%n", "Customer Name", name);
System.out.printf("%-18s : %s%n", "Consumer Number", consumerNo);
System.out.printf("%-18s : %d%n", "Units Consumed", units);
System.out.println("--------------------------------------");
System.out.printf("%-18s : Rs. %.2f%n", "Total Amount", billAmount);
System.out.printf("%-18s : %s%n", "Payment Status", paymentStatus);
System.out.println("======================================");
System.out.println("        Thank You! Visit Again        ");
System.out.println("======================================");

            try {
                FileWriter writer = new FileWriter("EB_Bills.txt", true);

                writer.write("======================================\n");
writer.write("          ELECTRICITY BILL            \n");
writer.write("======================================\n");
writer.write(String.format("%-18s : %s%n", "Bill Date", LocalDate.now()));
writer.write(String.format("%-18s : %s%n", "Bill ID", billId));
writer.write("--------------------------------------\n");
writer.write(String.format("%-18s : %s%n", "Customer Name", name));
writer.write(String.format("%-18s : %s%n", "Consumer Number", consumerNo));
writer.write(String.format("%-18s : %d%n", "Units Consumed", units));
writer.write("--------------------------------------\n");
writer.write(String.format("%-18s : Rs. %.2f%n", "Total Amount", billAmount));
writer.write(String.format("%-18s : %s%n", "Payment Status", paymentStatus));
writer.write("======================================\n");
writer.write("        Thank You! Visit Again        \n");
writer.write("======================================\n\n");

                writer.close();

                System.out.println("Bill saved successfully!");

            } catch (IOException e) {
                System.out.println("Unable to save bill!");
            }
        }
    }
        public static String generateBillId() {

        int billNumber = 1001;

        try {
            File file = new File("EB_Bills.txt");

            if (file.exists()) {
                Scanner reader = new Scanner(file);

                while (reader.hasNextLine()) {
                    String line = reader.nextLine();

                    if (line.startsWith("Bill ID")) {
                        String id = line.split(":")[1].trim();
                        int number = Integer.parseInt(id.substring(2));

                        if (number >= billNumber) {
                            billNumber = number + 1;
                        }
                    }
                }

                reader.close();
            }

        } catch (Exception e) {
            System.out.println("Error generating Bill ID!");
        }

        return "EB" + billNumber;
    }

    public static void viewBills() {

        try {
            File file = new File("EB_Bills.txt");
            Scanner reader = new Scanner(file);

            System.out.println("\n===== PREVIOUS BILL RECORDS =====");

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No previous bills found!");
        }
    }
}
