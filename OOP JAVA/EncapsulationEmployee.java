class Employee{
    private int salary;
    public void setsalary(int salary){
        if(salary>0){
            this.salary=salary;

        }
    }
    public int getsalary(){
        return salary;
    }
}
public class EncapsulationEmployee {
    public static void main(String[] args) {
        Employee e  = new Employee();
        e.setsalary(50000);
        System.out.println(e.getsalary());
    }
    
}
