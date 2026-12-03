public class TypesOfMethods {
    public static void add(){
        int a=10;
        int b=20;
        System.out.println(a+b);// User Defined 
        

    }
    public static void display(){
        //No Parameter, No Return Value
            System.out.println("Hello");
        }
        //Parameter, No Return Value
        public static void add(int a,int b){
            System.out.println(a+b);
        }
        //No Parameter,Return Value
        public static double number(){
            return 100;
        }
        //Parameter + Return Value
        public static int add2(int a,int b){
            return a+b;
        }
        
    public static void main(String[] args) {
        add();
       System.out.println(Math.sqrt(10));//Predefined
       display();
       add();
       number();
       add2(12, 22);

    }
    
}
