// This program takes a distance in kilometers from the user and converts it to miles.

import java.util.Scanner;

public class eight{

    public static void main(String[] args) {
        double km;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the distance in kilometers:");
        km = input.nextDouble();
        //input.close();
        double miles = km / 1.6;
        System.out.println(String.format("The total miles is %.2f mile for the given %.2f km", miles, km));
    }
}