// This program takes the course fee and a discount percentage from the user
import java.util.Scanner;

public class nineth {

    public static void main(String[] args) {
        double fee;
        double discountPercent;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the total course fee (in INR):");
        fee = input.nextDouble();
        System.out.println("Enter the discount percentage:");
        discountPercent = input.nextDouble();
        double discountAmount = fee * (discountPercent / 100);
        double finalFee = fee - discountAmount;
        System.out.println(String.format("The discount amount is INR %.2f and final discounted fee is INR %.2f", discountAmount, finalFee));
    }
}