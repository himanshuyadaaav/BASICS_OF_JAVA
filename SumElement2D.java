import java.util.Scanner;
public class SumElement2D {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int sum=0;
        int[][] arr=new int [3][4];
        System.out.println("Enter Elements: ");
        for(int i = 0;i<arr.length;i++){
            for(int j = 0;j<arr[i].length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("Array Elements:");
        for(int i =0;i<arr.length;i++){
            for(int j = 0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
                sum+=arr[i][j];
            }
            System.out.println();
        }
        System.out.print(sum);
    }
    
}
