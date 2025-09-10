import java.util.Scanner;

public class DivisibleBy5 {
   public DivisibleBy5() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter a number: ");
      int var2 = var1.nextInt();
      System.out.println("Is the number " + var2 + " divisible by 5? " + (var2 % 5 == 0));
   }
}
