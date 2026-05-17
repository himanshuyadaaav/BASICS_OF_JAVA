public class ArithmeticOperators {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        //Addition
        int sum = a+b;
        System.out.println("Addition(a+b): " +sum);
        //Substraction
        int sub = a-b;
        System.out.println("Substraction(a-b): " +sub);
        //Multiplication
        int multi = a*b;
        System.out.println("Multilpication(a*b): " +multi);
        //Division
        int div = a/b;
        System.out.println("Divion(a/b): " +div);
        //Modulus(Remainder)
        int mod = a%b;
        System.out.println("Modulus(a%b): " +mod);
        //Increament 
        a++;
        System.out.println("Increament(a++): " +a);
        //Decreament
        b--;
        System.out.println("Decreament(--b): " +b);
    }
    
}
