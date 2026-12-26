package pattern_Printing;

 
import java.util.Scanner;
public class UltaTriangle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter rows & columns:");
        // int m = sc.nextInt();
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n+1-i;j++){
                // System.out.print((char)(i+64));
                if(i%2!=0){
                     System.out.print((char)(i+64));
                }
                else if(i%2==0){
                     System.out.print(i);
                }
            }

            System.out.println();
        
        }
         
    }
    
}
