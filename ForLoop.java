public class ForLoop {

    public static void main(String[] args) {

        // Reverse counting
        for(int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        // Multiple variables in for loop
        for(int i = 1, j = 10; i <= 5; i++, j--) {
            System.out.println(i + " " + j);
        }
    }
}