public class Array2D {
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3},
            {2,3,4},
            {6,7,4}};  
            for(int i = 0;i<arr.length;i++){
                //i - controls rows
                for(int j = 0;j<arr[i].length;j++){
                    //j - controls columns
                    System.out.print(arr[i][j]+ " ");
                }
                System.out.println();
            }
                //Method 2
                int [][] arr2 = new int[2][2];
                arr2[0][0]=10;
                arr2[0][1]=20;
                arr2[1][0]=30;
                arr2[1][1]=40;
                  System.out.println();

                for(int i = 0;i<arr2.length;i++){
                for(int j = 0;j<arr2[i].length;j++){
                    System.out.print(arr2[i][j]+ " ");
                }
                System.out.println();
            


            }  
        
    }
    
}
