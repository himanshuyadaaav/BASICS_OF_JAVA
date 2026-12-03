import java.util.Scanner;
public class SquareCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int a = sc.nextInt();
        //Square
        int square=a*a;
        System.out.println("Square of " +a+ " : " +square);
        //Cube
        int cube = a*a*a;
        System.out.println("Cubic of " +a+ " : " +cube);


    }
    
}
