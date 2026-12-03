public class NumbersDifferentOverloading {
    static int plusMethodInt(int x,int y){
        return x+y;


    }
    static double plusMethodDouble(double x , double y){
        return x+y;
    }
    public static void main(String[] args) {
        int myNum1=plusMethodInt(8, 5);
        double myNum2=plusMethodDouble(2.3, 22.3);
        System.out.println("Int is: "+myNum1);
        System.out.println("Double "+myNum2);
    }
    
}
