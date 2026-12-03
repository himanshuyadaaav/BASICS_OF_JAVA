import java.util.Scanner;
public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("***Average Calculator***");
        System.out.println("Enter First Number:");
        double num1 = sc.nextDouble();
        System.out.println("Enter Second Number:");
        double num2 = sc.nextDouble();
        System.out.println("Enter Third Number:");
        double num3 = sc.nextDouble();
        double avg = (num1+num2+num3)/3;
        System.out.println("Average Of Given Numbers: " +avg);
    }
}
