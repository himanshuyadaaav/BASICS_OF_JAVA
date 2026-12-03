public class ArrayForEach {
    public static void main(String[] args) {
            String[] cars = {"Volvo","BMW","Honda","Suzuki"};
            for(String car:cars){
                System.out.println(car);
            }
            String seats[]={"jenny","Raj","Rohit","Satyam","Nitish"};
            for(int i =0;i<seats.length;i++){
                System.out.println("Seat Number "+i+" is taken by "+seats[i]);
            }
    }
    
}
