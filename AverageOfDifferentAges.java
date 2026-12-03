public class AverageOfDifferentAges {
    public static void main(String[] args) {
        int ages[]={10,23,12,34,55,46};
        float avg;
        int sum = 0;
        int length = ages.length;
        for(int age:ages){
            sum+=age;

        }
        avg = sum/length;
        System.out.println("The Average Of Different Ages = "+avg);
    }

    
}
