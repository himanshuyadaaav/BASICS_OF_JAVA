public class FindLowestAge {
    public static void main(String[] args) {
        int ages[] = {20,30,40,50,45,43};
        int length = ages.length;
        int LowestAge=ages[0];
        for(int age:ages){
            if(LowestAge>age){
                LowestAge=age;

            }
        }
        System.out.println("The Lowest Age in The Array is : "+LowestAge);
    }
    
}
