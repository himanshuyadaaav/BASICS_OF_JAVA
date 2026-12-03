public class ArrayLoop {
    public static void main(String[] args) {
        String[] cars = {"BMW","TATA","Honda","Suzuki","Mazada"};
        for(int i = 0;i<cars.length;i++){
            System.out.println(cars[i]);
        }
        for(int i = cars.length-1;i>=0;i--){
            System.out.println(cars[i]);
        }
        //Numbers

    
        int[] nums = {10,20,30,40,50};
        
        for(int i = 0;i<nums.length;i++){
            System.out.println(nums[i]);
        }
        int sum = 0;
        for(int i = nums.length-1;i>=0;i--){
            
            sum+=nums[i];
            System.out.println(nums[i]);
        }
        System.out.println("Sum = "+sum);

    }
}
