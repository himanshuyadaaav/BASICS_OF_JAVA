class animal{
    void eat (){
        System.out.println("Animal is eating");
    }
}
class dog extends animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}
class puppy extends dog{
    void weep(){
        System.out.println("Puppy is weeping");
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        
        puppy p =new puppy();
      
        p.eat();
        p.bark();
        p.weep();
    
    }
    
}
