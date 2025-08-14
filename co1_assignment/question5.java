package co1_assignment;
import java.util.Scanner;
public class question5 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of salespersons: ");
        int salespersons = sc.nextInt();
        System.out.print("Enter number of months: ");
        int months = sc.nextInt();
        double[][] sales = new double[salespersons][months];
        for (int i = 0; i < salespersons; i++) {
            System.out.println("Enter sales for salesperson " + (i + 1) + ":");
            for (int j = 0; j < months; j++) {
                System.out.print("Month " + (j + 1) + ": ");
                sales[i][j] = sc.nextDouble();
            }
        }
        for (int i = 0; i < salespersons; i++) {
            double total = 0;
            for (int j = 0; j < months; j++) {
                total += sales[i][j];
            }
            double avg = total / months;
            String category;
            if (avg >= 80000) category = "Excellent";
            else if (avg >= 50000) category = "Good";
            else if (avg >= 30000) category = "Average";
            else category = "Poor";
            System.out.println("\nSalesperson " + (i + 1) + " Report:");
            System.out.print("Monthly Sales: ");
            for (int j = 0; j < months; j++) {
                System.out.print(sales[i][j] + " ");
            }
            System.out.println("\nTotal Annual Sales: " + total);
            System.out.println("Average Monthly Sales: " + avg);
            System.out.println("Performance: " + category);
        }
    }
}
