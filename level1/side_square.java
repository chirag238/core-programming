// This program calculates the side length of a square based on its perimeter,
import java.util.Scanner;

public class side_square {

    public static void main(String[] args) {
        double perimeter;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the perimeter of the square:");
        perimeter = input.nextDouble();
        double side = perimeter / 4.0;
        System.out.println(String.format("The length of the side is %.2f whose perimeter is %.2f", side, perimeter));
    }
}