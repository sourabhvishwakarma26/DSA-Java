package pattern_Printing.methods;

public class ReturnType {
    public static int sum(int a , int b, int c){
        System.out.println("Sum of three numbers is:"+a+","+b+","+c);
        return a+b+c;

    }


    public static void main(String[] args) {
        System.out.println(sum(4,5,3));
        
    }
    
}
