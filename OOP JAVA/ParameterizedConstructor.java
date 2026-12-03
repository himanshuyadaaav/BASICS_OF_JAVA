class student{
    String name;
    student(String n){
        name=n;

    }
    void display(){
        System.out.println("Name: "+name);
    }
}
public class ParameterizedConstructor {
    public static void main(String[] args) {
        student s1 = new student("Himanshu");
        s1.display();
    }
    
}
