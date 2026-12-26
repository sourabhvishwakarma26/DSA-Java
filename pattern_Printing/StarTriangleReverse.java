package pattern_Printing;
import java.util.Scanner;
public class StarTriangleReverse {
     
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int m = sc.nextInt();
        int n = sc.nextInt();
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n;j++){
//                 if(i+j<=n){
//                 System.out.print(" ");
//                 }
//                 else {
//                     System.out.print("*");
//                 }
    
// }
//         System.out.println();
//         }
            
        for(int i=1;i<=n;i++){
           for(int j=1;j<=n-i;j++)
               System.out.println(" ");
           }
           for(int j=1;j<=i;j++){
               System.out.println("* ");
           }
           System.out.println();
    }
}