class student{
    student(){
        System.out.println("Default Constructor");

    }
    student(String n){
        System.out.println("Name: "+n);
    }
}
public class ConstructorOverloading {
    public static void main(String[] args) {
        student s1 = new student();
        student s2 = new student("Himanshu Yadav");
    }
    
}
