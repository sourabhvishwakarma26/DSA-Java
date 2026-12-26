import java.util.Scanner;
public class reverseSum {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
      //  int n = sc.nextInt();
      int n = 12345,sum;
      int original=n;
      int rev = 0;
      while(n!=0){
      int lastDigit = n%10;
      rev = rev*10+lastDigit;
    //   sum=sum+lastDigit;
      n/=10;
      }
      sum=original+rev;
      System.out.println(sum);
    }
}

