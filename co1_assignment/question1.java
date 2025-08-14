package co1_assignment;
import java.time.Duration;
import java.time.LocalTime;
import java.util.Scanner;
public class question1 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start time (HH:mm): ");
        String startInput = sc.nextLine();
        System.out.print("Enter end time (HH:mm): ");
        String endInput = sc.nextLine();

        LocalTime start = LocalTime.parse(startInput);
        LocalTime end = LocalTime.parse(endInput);
        if (end.isBefore(start)) {
            end = end.plusHours(24);
        }
        Duration duration = Duration.between(start, end);
        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();
        System.out.println("Total time worked: " + hours + " hours " + minutes + " minutes");
    }
}
