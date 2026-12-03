public class ThisWithParameterized {
    int modelYear;
    String modelName;
    public ThisWithParameterized(String modelName){
        this(2026,modelName);
    }
    public ThisWithParameterized(int modelYear, String modelName){
        this.modelYear=modelYear;
        this.modelName=modelName;

    }
    public void printInfo(){
        System.out.println(modelYear+" "+modelName);

    }
    public static void main(String[] args) {
        ThisWithParameterized car1 = new ThisWithParameterized("Honda");
        ThisWithParameterized car2 = new ThisWithParameterized(2026, "Mustang");
        car1.printInfo();
        car2.printInfo();
    }
    
}
