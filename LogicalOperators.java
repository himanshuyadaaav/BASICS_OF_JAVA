public class LogicalOperators {
    public static void main(String[] args) {
        int age = 20;
        int marks = 75;
        //AND Operator &&
        System.out.println("AND Operator (age>18 && marks>50) : " +(age>18 && marks>50));
        //OR Operator (||)
        System.out.println("OR Operator (age<18 || marks>50) : " +(age>18 || marks>50));
        //NOT Operator
        boolean isStudent = true;
        System.out.println("NOT Operator (!isStudent) : " +(!isStudent));
        //More Examples 
        int a = 10, b=5;
        System.out.println("\n(a>b) && (a>0) : " +(a>b && a>0));
        System.out.println("(a<b || b>0) : " +(a<b || b>0));
        System.out.println("!(a>b) : " +!(a>b));
    }
    
}
