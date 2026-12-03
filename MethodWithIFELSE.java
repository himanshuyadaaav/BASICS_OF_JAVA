public class MethodWithIFELSE {
    public static void CheckAge(int age){
        if(age<18){
            System.out.println("Access Denied - You are not old enough");
        }
        else{
            System.out.println("Access Granted - You are old enough");
        }
    }
    public static void main(String[] args) {
        CheckAge(20);
    }
}
