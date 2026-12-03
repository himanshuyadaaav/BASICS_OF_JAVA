public class ArrayNewKeyword {
    public static void main(String[] args) {
        String[] cars=new String[4];
        cars[0]="Bmw";
        cars[1]="Ford";
        cars[2]="Maruti";
        cars[3]="Honda";
        System.out.println(cars[0]);

        //With New Keyword
        String[] cars1 =new String[]{"TATA","motors","Defender"};
        System.out.println(cars1[1]);
    }
    
}
