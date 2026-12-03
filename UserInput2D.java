import java.util.Scanner;
public class UserInput2D {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int[][] arr = new int[2][3];
        System.out.println("Enter Elements: ");
        for(int i = 0;i<arr.length;i++){
            //i - controls rows
            for(int j = 0; j<arr[i].length;j++){
                arr[i][j]=sc.nextInt();


            }
           
        }
       System.out.println("Array Element: ");
       for(int i = 0; i<arr.length;i++){
        for(int j = 0;j<arr[i].length;j++){
            System.out.print(arr[i][j]+ " ");
        }
         System.out.println();
       }
      

    }
    
    
}
