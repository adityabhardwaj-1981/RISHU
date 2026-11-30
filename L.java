import java.util.*;
public class L {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc. nextInt();
        int d1= n%10;
        int d2 =(n/10)%10;
        int d3=n/10;
        int reverse=d1*100 +d2*10+d3;

        System.out.println(reverse);
        

    }
    
}
