public class ThisExample {
    int x;
    public ThisExample(int x){
        this.x = x;
        
    }
    public static void main(String[] args) {
        ThisExample This = new ThisExample(5);
        System.out.println("The Value of x = "+This.x);
    }
    
}
