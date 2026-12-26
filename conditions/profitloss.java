import java.util.Scanner;
public class profitloss{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("ENTER A Selling price:");  
    double sp = sc.nextInt();
    System.out.println("ENTER A cost price:");
    double cp = sc.nextInt();
    
    if(sp>cp){
        System.out.println("PROFIT:"+(sp-cp));
    }
    else{
        System.out.println("LOSS:"+(cp-sp));
    }
    }
} 