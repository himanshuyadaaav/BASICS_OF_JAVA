import java.util.Scanner;
public class MatrixAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr1[][]=new int[3][3];
        int arr2[][] = new int[3][3];
        int[][] sum = new int[3][3];
        System.out.println("Enter First Matrix: ");
        for(int i =0;i<arr1.length;i++){
            for(int j =0;j<arr1[i].length;j++){
                arr1[i][j]=sc.nextInt();

            }
        
        }
        System.out.println("Enter Second Matrix: ");
        for(int i =0;i<arr2.length;i++){
            for(int j = 0;j<arr2[i].length;j++){
                arr2[i][j]=sc.nextInt();
            }
        
        }
        //Matrix Addition
        for(int i =0;i<arr1.length;i++){
            for(int j=0;j<arr1[i].length;j++){
                sum[i][j]=arr1[i][j]+arr2[i][j];
            }
            
        }
        System.out.println("Sum Matrix: ");
        for(int i = 0;i<sum.length;i++){
            for(int j=0;j<sum[i].length;j++){
                System.out.print(sum[i][j]+" ");
            }
             System.out.println();

        }
       
    }
    
}
