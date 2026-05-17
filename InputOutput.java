import java.util.Scanner;
public class InputOutput{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Integer Input
        System.out.println("Enter Your Age: ");
        int age = sc.nextInt();
        //float Input
        System.out.println("Enter Your Marks: ");
         float marks = sc.nextFloat();
        //String Input
        System.out.println("Enter Your Name: ");
        String name = sc.next();
        //Output
        System.out.println("\n---Output---");
        System.out.println("Name: " +name);
        System.out.println("Age: " +age);
        System.out.println("Marks: " +marks);
         

        
        
    }
}