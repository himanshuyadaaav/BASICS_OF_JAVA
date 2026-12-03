class animal{
    void sound(){
        System.out.println("Animal Sound");
    }
}
class dog extends animal{
    @Override
    void sound(){
        System.out.println("Dog Barks");
    }
}
public class InheritanceOverriding {
    public static void main(String[] args) {
        dog d = new dog();
        d.sound();
    }
    
}
