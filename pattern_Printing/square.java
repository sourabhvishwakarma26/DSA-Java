package pattern_Printing;

  
import java.util.Scanner;
public class square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows :");
        int m = sc.nextInt();
         
        for(int i=1;i<=m;i++){
            for(int j=1;j<=m;j++){
                System.out.print("* ");
            }
            System.out.println();
        
        }
         
    }
    
}
