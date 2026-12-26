 
import java.util.Scanner;

 public class SumOfEven {
    public static void main(String[] var0) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number");
    int n = sc.nextInt();
    int sum=0;
    while(n!= 0) {
        int lastDigit = n%10;
        if(lastDigit%2==0){ 
        sum=sum+lastDigit;}
        n/=10;
        }   
        System.out.println(sum);
   }
}


