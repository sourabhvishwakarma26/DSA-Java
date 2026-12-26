package pattern_Printing;

 
import java.util.Scanner;
public class number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows & columns:");
        int m = sc.nextInt();
         
        for(int i=1;i<=m;i++){
    
            for(int j=1;j<=m;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        
        }
         
    }
    
}

