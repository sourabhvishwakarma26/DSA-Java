package arrays;
import java.util.Scanner;
public class sum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enetr array size: ");
        int n = sc.nextInt();
        int [] arr= new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.println("arr["+i+"]");
            arr[i] = sc.nextInt();
        }
        int sum = 1;
        for(int i=0;i<arr.length;i++){
            sum = sum * arr[i];

        }
        System.out.println("Sum :"+sum);
        
    }
}