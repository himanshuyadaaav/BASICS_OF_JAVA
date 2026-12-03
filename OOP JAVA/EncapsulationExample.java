class student{
    private String Name;
    public String getName(){
        return Name;

    }
    public void SetName(String Name){
        this.Name=Name;
    }
}

public class EncapsulationExample {
    public static void main(String[] args) {
        student s  = new student();
        s.SetName("Himanshu");
        System.out.println(s.getName());
    }
    
}
