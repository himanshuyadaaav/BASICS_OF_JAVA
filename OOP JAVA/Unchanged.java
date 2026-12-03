public class Unchanged {
    int x = 112;
    public static void main(String[] args) {
        Unchanged myNum1=new Unchanged();
        Unchanged myNum2=new Unchanged();
        myNum2.x=112;
        System.out.println(myNum1.x);
        System.out.println(myNum2.x);
    }
    
}
