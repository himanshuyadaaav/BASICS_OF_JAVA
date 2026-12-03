class calculator{
     int add(int a, int b){
        return a+b;
    }
}
public class CalculatorWithReturn {
    public static void main(String[] args) {
        calculator c = new calculator();
        int result=c.add(22, 222);
        System.out.println(result);
    }
    
}
