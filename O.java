import java.util.*;
public class O {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int sec = sc.nextInt();
        int min = sec/60;
        int rem = min%60;
        System.out.println(min + "min" + rem+"sec");

        
    }
    
}
