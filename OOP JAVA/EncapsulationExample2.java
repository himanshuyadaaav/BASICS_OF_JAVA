class student{
    private int age;
    public void Setage(int age){
        if(age>0){
            this.age=age;
        }
    }
    public int getage(){
        return age;
    }

}

public class EncapsulationExample2 {
    public static void main(String[] args) {
        student s = new student();
         s.Setage(12);
        System.out.println(s.getage());
    }

    
}
