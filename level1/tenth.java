// Import the Scanner class to get user input.
import java.util.Scanner;

public class tenth {

    public static void main(String[] args) {
        double centimeters;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your height in centimeters:");
        centimeters = input.nextDouble();
        double totalInches = centimeters / 2.54;
        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;
        System.out.println(String.format("Your Height in cm is %.2f while in feet is %d and inches is %.2f", centimeters, feet, inches));
    }
}