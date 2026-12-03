import java.util.Scanner;
public class ConvertTempreture {
    public static void main(String[] args) {
        //Celsius to Fahrenheit
        //formula - (C*9/5)+32
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Tempreture in Celsius:");
        double celsius=sc.nextDouble();
        double fahrenheit=(celsius*9/5)+32;
        System.out.println("Convereted Celsius into Fahrenheit: " +fahrenheit);

    }
    
}
