import java.util.Scanner;
public class SimpleIntrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("***Simple Intrest Calculator***");
        System.out.println("Enter Priciple: ");
        double principle=sc.nextDouble();
        System.out.println("Enter Rate: ");
        double rate=sc.nextDouble();
        System.out.println("Enter Time: ");
        double time = sc.nextDouble();
        double SI = (principle*rate*time)/100;
        System.out.println("Simple Intrest: " +SI);

    }
    
}
