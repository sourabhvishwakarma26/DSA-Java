package pattern_Printing.methods.Array;
import java.util.Scanner;
public class inputArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter lenght of index :");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<=n-1;i++){
            System.out.print("arr["+i+"]");
            arr[i] = sc.nextInt();     
        }
        for(int i=0;i<=n-1;i++)
            System.out.print(arr[i]+" ");
    }
    
}
