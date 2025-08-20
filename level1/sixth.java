// This program calculates the discount and final fee for a university course.
public class sixth {

    public static void main(String[] args) {
        double fee = 125000.0;
        double discountPercent = 10.0;
        double discountAmount = fee * (discountPercent / 100);
        double finalFee = fee - discountAmount;
        System.out.println(String.format("The discount amount is INR %.2f and final discounted fee is INR %.2f", discountAmount, finalFee));
    }
}