import java.util.Scanner;
public class SDPD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();
        int b=sc.nextInt();
        //Sum
        int sum = a+b;
        System.out.println("Sum Of Two Numbers: " +sum);
        //Difference
        int difference = a-b;
        System.out.println("Difference Of Two Numbers: " +difference);
        //Product 
        int product = a*b;
        System.out.println("Product Of Two Numbers: " +product);
        //Division 
        int division = a/b;
        System.out.println("Division Of Two Numbers: " +division);

    }
    
}
