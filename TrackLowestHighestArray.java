public class TrackLowestHighestArray {
    public static void main(String[] args) {
        int nums[]={10,22,33,44,121,445,2222};
        int max = nums[0];
        int min=nums[0];
        for(int n : nums){
            if(n>max){
                max = n;

            }
            if(n<min){
                min=n;
            }

        }
        System.out.println("Max is : "+max);
        System.out.println("Min is : "+min);
    }
    
}
