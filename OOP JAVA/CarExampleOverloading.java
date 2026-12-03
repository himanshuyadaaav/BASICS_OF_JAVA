class car{
    void start(){
        System.out.println("Car Started");
    }
    void stop(){
        System.out.println("Car Stopped");
    }
}
public class CarExampleOverloading {
    public static void main(String[] args) {
        car c = new car();
        c.start();
        c.stop();
    }
    
}
