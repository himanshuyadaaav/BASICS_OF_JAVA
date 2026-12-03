class calculator{
    int add(int a, int b){
        return a+b;

    }
    int add(int a, int b, int c){
        return a+b+c;
    }
}
public class OverloadingExample {
    public static void main(String[] args) {
        calculator c = new calculator();
        System.out.println(c.add(121, 111));
        System.out.println(c.add(22, 123, 3));
    }
    
}
