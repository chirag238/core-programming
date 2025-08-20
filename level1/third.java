// This program converts a distance from kilometers to miles.
public class third{
    public static void main(String[] args) {
        double kilometers = 10.8;
        double conversionFactor = 1.6;
        double miles = kilometers * conversionFactor;
        System.out.println(String.format("The distance %.2f km in miles is %.2f", kilometers, miles));
    }
}