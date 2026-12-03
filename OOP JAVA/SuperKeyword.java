class animal{
    String color = "Blue";
    void eat(){
        System.out.println("Animal is eating");
    }
}
class dog extends animal{
    String color = "White";
    void bark(){
        System.out.println("Dog is barking");
         System.out.println(super.color);
         System.out.println("Dog is : "+color);
    
    }
}
public class SuperKeyword {
    public static void main(String[] args) {
        dog d = new dog();
        d.bark();
       
    }
    
}
