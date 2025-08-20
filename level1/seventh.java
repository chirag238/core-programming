// This program calculates the volume of the Earth in cubic kilometers and cubic miles.
public class seventh {

    public static void main(String[] args) {
        
        // Define constants for the mathematical formula and Earth's radius.
        final double PI = 3.141;
        final double EARTH_RADIUS_KM = 6378.0;

        // The conversion factor from kilometers to miles (1 km = 0.621371 miles).
        final double KM_TO_MILES_CONVERSION = 0.621;

        // Calculate the volume in cubic kilometers using the formula for the volume of a sphere: (4/3) * pi * r^3.
        double volumeInCubicKm = (4.0 / 3.0) * PI * Math.pow(EARTH_RADIUS_KM, 3);
        
        // Convert the Earth's radius to miles.
        double earthRadiusMiles = EARTH_RADIUS_KM * KM_TO_MILES_CONVERSION;

        // Calculate the volume in cubic miles.
        double volumeInCubicMiles = (4.0 / 3.0) * PI * Math.pow(earthRadiusMiles, 3);

        // Print the final output in a single statement using a formatted string.
        // We use %.2e to display the large numbers in scientific notation for better readability.
        System.out.println(String.format("The volume of earth in cubic kilometers is %.2e and cubic miles is %.2e", volumeInCubicKm, volumeInCubicMiles));
    }
}