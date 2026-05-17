public class LoopControlBreak {
public static void main(String[] args) {
    //Stops Loops Immediately
    for(int i =1;i<=10;i++){
        if(i==5) break;
        System.out.println(i);
    }
    //Continue - Skip Current Iteration
    for(int i=1;i<=5;i++){
        if(i==3)
        continue;
        System.out.println(i);
    }
    //Nested Loop - Loop Inside Loop
    for(int i=1;i<=3;i++){
        for(int j=1;j<=3;j++){
            System.out.println("# ");
        }
        System.out.println();
    }
}    
}
