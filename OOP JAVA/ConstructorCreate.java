public class ConstructorCreate {
    int x;
    public ConstructorCreate(){
        x=6;
    }
    public static void main(String[] args) {
        ConstructorCreate constr  = new ConstructorCreate();
        System.out.println(constr.x);
    }
    
}
