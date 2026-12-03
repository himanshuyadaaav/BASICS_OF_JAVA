class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class dog extends Animal{
    void barks(){
        System.out.println("Dog is barking");
    }
}
public class SingleInheritance {
    public static void main(String[] args) {
        dog d = new dog();
        d.eat();
        d.barks();
    
    }
    
}
