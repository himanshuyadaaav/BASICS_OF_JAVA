import java.util.Scanner;
public class LastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num  = sc.nextInt();

         // Use Math.abs() to handle negative numbers correctly
         int LastDigit= Math.abs(num % 10);

          System.out.println("The last digit is: " + LastDigit);

    }
    
}
