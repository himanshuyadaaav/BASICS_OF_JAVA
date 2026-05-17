import java.util.Scanner;
public class IfelseLadder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Marks: ");
        float marks = sc.nextFloat();
        if(marks>=90){
            System.out.println("Grade A");

        }
        else if(marks>=75){
            System.out.println("Grade B");

        }
        else if(marks>=50){
            System.out.println("Grade C");
        }
        else{
            System.out.println("Fail");
            
        }

    }
    
}
