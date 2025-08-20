// Create a program to calculate the profit and loss in number and percentage based on the cost price of INR 129 and the selling price of INR 191. 
// Hint => 
// Use a single print statement to display multiline text and variables.
// Profit = selling price - cost price
// Profit Percentage = profit / cost price * 100
// I/P => NONE
// O/P => 
// The Cost Price is INR ___ and Selling Price is INR ___
// The Profit is INR ___ and the Profit Percentage is ___

// This program calculates the profit and profit percentage from given cost and selling prices.
public class fourth {
    public static void main(String[] args) {
        int costPrice = 129;
        int sellingPrice = 191;

        int profit = sellingPrice - costPrice;
        double profitPercentage = (profit * 100.0) / costPrice;

        System.out.println("Cost Price is INR " + costPrice);
        System.out.println("Selling Price is INR " + sellingPrice);
        System.out.println("The Profit is INR " + profit);
        System.out.println("The Profit Percentage is " + profitPercentage + "%");
    }
}