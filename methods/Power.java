package pattern_Printing.methods;
import java.util.Scanner;
public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // int c = sc.nextInt();

        int pow = 1;
        for(int i=1;i<=b;i++){
            pow = pow*a;
            System.out.println(Math.max(a,Math.min(b,Math.max(c,d))));
            
        }
        System.out.println(pow);

        
    }
    
}
