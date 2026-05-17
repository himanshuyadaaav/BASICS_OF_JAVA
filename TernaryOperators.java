public class TernaryOperators {
    public static void main(String[] args) {
        int age = 20;
        String result = age >= 18 ? "Adult" : "Not Adult";
        System.out.println(result);
        //Simple Ternary Oprator Example
        int sum =10;
        String result2 = (sum%2==0) ? "Even" : "Odd";
        System.out.println(result2);
        //Nested Ternary Operator Example
        int num = 5;
        String result3 = (num > 0) ? (num%2 == 0 ? "Positive Even" : "Positive Odd") : (num < 0 ? "Negative" : "Zero");
        System.out.println(result3);
        // Ternary Operator with Full Example
        int a = 12, b = 20;
        //Find the maximum of two numbers using ternary operator
        int max = (a > b) ? a : b; 
        System.out.println("Maximum of " + a + " and " + b + " is: " + max);

        //Even or Odd using Ternary Operator
        int number = 15;
        String evenOdd = (number % 2 == 0) ? "Even" : "Odd";
        System.out.println(number + " is " + evenOdd);  
        //Passm  Or Fail using Ternary Operator
        int marks = 35;
        String passFail = (marks >= 40) ? "Pass" : "Fail";
        System.out.println("Marks: " + marks + " - " + passFail);
        
    }
}
