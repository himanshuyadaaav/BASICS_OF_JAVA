import java.util.Scanner;;

public class Ifelse{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int num =sc.nextInt();
        if(num%2==0){
            System.out.println("Even Number is: " +num );

        }
        else{
            System.out.println("Odd Number is: " +num);
        }
    }

    
}
