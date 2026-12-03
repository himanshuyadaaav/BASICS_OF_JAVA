class animal{
    animal(){
        System.out.println("Animal Constructor");
    }
}
class dog extends animal{
    dog(){
        System.out.println("Dog Constructor");
    }
}
public class ConstructorInheritance {
    public static void main(String[] args) {
        dog d = new dog();
    }
    
}
