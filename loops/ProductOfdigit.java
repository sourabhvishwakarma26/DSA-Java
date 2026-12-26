import java.util.Scanner;
public class ProductOfdigit {
    public static void main(String[] var0) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number");
    int n = sc.nextInt();
    int product=1;
    if(n==0)
        product=1;
    while(n!= 0) {
        int lastDigit = n%10;
        product=product*lastDigit;
        n/=10;
    }

    System.out.println(product);
   }
}


