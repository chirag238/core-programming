// This program takes the base and height of a triangle from the user
import java.util.Scanner;

public class areaoftriangle {

    public static void main(String[] args) {
        double base;
        double height;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the base of the triangle in inches:");
         base = input.nextDouble();
        System.out.println("Enter the height of the triangle in inches:");
        height = input.nextDouble();
        double areaInSqInches = 0.5 * base * height;
        final double SQ_INCH_TO_SQ_CM = 2.54 * 2.54;
        double areaInSqCentimeters = areaInSqInches * SQ_INCH_TO_SQ_CM;
        System.out.println(String.format("The area of the triangle is %.2f square inches and %.2f square centimeters.", areaInSqInches, areaInSqCentimeters));
    }
}