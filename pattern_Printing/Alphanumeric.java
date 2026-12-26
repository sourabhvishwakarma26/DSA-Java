package pattern_Printing;

 
import java.util.Scanner;
public class Alphanumeric{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter rows & columns:");
        // int m = sc.nextInt();
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if(i%2!=0){
                    System.out.print(j+" ");
                }
                else if (i%2==0) {
                    System.out.print((char)(j+64)+" ");
                }
            }
            System.out.println();
        
        }
         
    }
    
}
