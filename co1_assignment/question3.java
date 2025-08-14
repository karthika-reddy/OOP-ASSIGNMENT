package co1_assignment;
import java.util.Scanner;
public class question3 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        String tempStr = sc.nextLine();
        float tempFloat = Float.parseFloat(tempStr);
        double tempDouble = Double.parseDouble(tempStr);
        int tempInt = (int) tempDouble; // truncates decimal
        System.out.println("Float value: " + tempFloat);
        System.out.println("Double value: " + tempDouble);
        System.out.println("Integer value: " + tempInt);
    }
}
