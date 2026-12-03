import java.util.Scanner;
public class PrintRemainders {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         // Input the first number (Dividend)
        System.out.println("Enter First Number:");
        int num1 = sc.nextInt();
        //Input the second number (Divisior)
        System.out.println("Enter Second Number:");
        int num2=sc.nextInt();
        System.out.println("Remainder Of Numbers: " +num1%num2);

    }
    
}
